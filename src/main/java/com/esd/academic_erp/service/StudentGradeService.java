
package com.esd.academic_erp.service;

import com.esd.academic_erp.dto.StudentGradeResponse;
import com.esd.academic_erp.dto.AssignGradeRequest;
import com.esd.academic_erp.dto.BulkGradeRequest;

import com.esd.academic_erp.entity.Employee;
import com.esd.academic_erp.entity.FacultyCourse;
import com.esd.academic_erp.entity.Student;
import com.esd.academic_erp.entity.StudentCourse;
import com.esd.academic_erp.entity.Grade;

import com.esd.academic_erp.repository.EmployeeRepository;
import com.esd.academic_erp.repository.FacultyCourseRepository;
import com.esd.academic_erp.repository.StudentRepository;
import com.esd.academic_erp.repository.StudentCourseRepository;
import com.esd.academic_erp.repository.GradeRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class StudentGradeService {

    private final EmployeeRepository employeeRepository;
    private final FacultyCourseRepository facultyCourseRepository;
    private final StudentRepository studentRepository;
    private final StudentCourseRepository studentCourseRepository;
    private final GradeRepository gradeRepository;

    public StudentGradeService(
            EmployeeRepository employeeRepository,
            FacultyCourseRepository facultyCourseRepository,
            StudentRepository studentRepository,
            StudentCourseRepository studentCourseRepository,
            GradeRepository gradeRepository) {

        this.employeeRepository = employeeRepository;
        this.facultyCourseRepository = facultyCourseRepository;
        this.studentRepository = studentRepository;
        this.studentCourseRepository = studentCourseRepository;
        this.gradeRepository = gradeRepository;
    }

    // Find faculty using email
    private Employee getFaculty(String email) {

        return employeeRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Faculty member not found"
                        ));
    }

    // Verify that faculty teaches the selected course
    private void checkFacultyCourseAccess(
            Integer facultyId,
            Integer courseId) {

        List<FacultyCourse> assignments =
                facultyCourseRepository.findByFaculty(facultyId);

        boolean hasAccess = assignments.stream()
                .anyMatch(fc ->
                        fc.getCourseId().equals(courseId));

        if (!hasAccess) {
            throw new IllegalArgumentException(
                    "You are not assigned to this course"
            );
        }
    }

    // Convert student and enrollment details into a DTO
    private StudentGradeResponse convertToResponse(
            Student student,
            StudentCourse studentCourse) {

        Integer gradeId = studentCourse.getGradeId();

        String letterGrade = null;
        Double gradePoints = null;

        if (gradeId != null) {

            Grade grade = gradeRepository.findById(gradeId)
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Grade not found"
                            ));

            letterGrade = grade.getLetterGrade();

            gradePoints = grade.getGradePoints() == null
                    ? null
                    : grade.getGradePoints().doubleValue();
        }

        return new StudentGradeResponse(
                student.getStudentId(),
                student.getRollNumber(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                gradeId,
                letterGrade,
                gradePoints,
                studentCourse.getComments()
        );
    }

    // Display all students enrolled in a selected course
    @Transactional(readOnly = true)
    public List<StudentGradeResponse> getCourseStudents(
            String email,
            Integer courseId) {

        Employee faculty = getFaculty(email);

        checkFacultyCourseAccess(
                faculty.getEmployeeId(),
                courseId
        );

        List<StudentCourse> enrollments =
                studentCourseRepository.findByCourseId(courseId);

        List<StudentGradeResponse> responses = new ArrayList<>();

        for (StudentCourse enrollment : enrollments) {

            Student student = studentRepository.findById(
                    enrollment.getStudentId()
            ).orElseThrow(() ->
                    new IllegalArgumentException(
                            "Student not found"
                    ));

            responses.add(
                    convertToResponse(student, enrollment)
            );
        }

        return responses;
    }

    // Assign grade to one student
    @Transactional
    public void assignGrade(
            String email,
            Integer courseId,
            Integer studentId,
            AssignGradeRequest request) {

        Employee faculty = getFaculty(email);

        checkFacultyCourseAccess(
                faculty.getEmployeeId(),
                courseId
        );

        StudentCourse enrollment = studentCourseRepository
                .findByCourseIdAndStudentId(courseId, studentId)
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Student is not enrolled in this course"
                        ));

        Grade grade = gradeRepository.findById(
                request.getGradeId()
        ).orElseThrow(() ->
                new IllegalArgumentException(
                        "Invalid grade ID"
                ));

        // Update the existing enrollment
        enrollment.setGradeId(grade.getGradeId());
        enrollment.setComments(request.getComments());

        studentCourseRepository.save(enrollment);
    }

    // Assign the same grade to multiple students
    @Transactional
    public void assignBulkGrades(
            String email,
            Integer courseId,
            BulkGradeRequest request) {

        Employee faculty = getFaculty(email);

        checkFacultyCourseAccess(
                faculty.getEmployeeId(),
                courseId
        );

        // Validate the selected grade once
        Grade grade = gradeRepository.findById(
                request.getGradeId()
        ).orElseThrow(() ->
                new IllegalArgumentException(
                        "Invalid grade ID"
                ));

        List<StudentCourse> enrollmentsToUpdate =
                new ArrayList<>();

        Set<Integer> processedStudents = new HashSet<>();

        // Validate every selected student before saving
        for (Integer studentId : request.getStudentIds()) {

            if (!processedStudents.add(studentId)) {
                throw new IllegalArgumentException(
                        "Duplicate student selected: " + studentId
                );
            }

            StudentCourse enrollment = studentCourseRepository
                    .findByCourseIdAndStudentId(courseId, studentId)
                    .stream()
                    .findFirst()
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Student " + studentId
                                            + " is not enrolled in this course"
                            ));

            // Apply the same grade and comment to each student
            enrollment.setGradeId(grade.getGradeId());
            enrollment.setComments(request.getComments());

            enrollmentsToUpdate.add(enrollment);
        }

        // Save all updated enrollments together
        studentCourseRepository.saveAll(enrollmentsToUpdate);
    }
}
