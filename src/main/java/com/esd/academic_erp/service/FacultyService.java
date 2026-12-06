
package com.esd.academic_erp.service;

import com.esd.academic_erp.dto.CourseResponse;
import com.esd.academic_erp.entity.Course;
import com.esd.academic_erp.entity.Employee;
import com.esd.academic_erp.entity.FacultyCourse;
import com.esd.academic_erp.repository.CourseRepository;
import com.esd.academic_erp.repository.EmployeeRepository;
import com.esd.academic_erp.repository.FacultyCourseRepository;

import org.springframework.stereotype.Service;

import java.util.List;


import com.esd.academic_erp.exception.ResourceNotFoundException;
import com.esd.academic_erp.exception.UnauthorizedAccessException;

@Service
public class FacultyService {

    private final EmployeeRepository employeeRepository;
    private final FacultyCourseRepository facultyCourseRepository;
    private final CourseRepository courseRepository;

    public FacultyService(
            EmployeeRepository employeeRepository,
            FacultyCourseRepository facultyCourseRepository,
            CourseRepository courseRepository) {

        this.employeeRepository = employeeRepository;
        this.facultyCourseRepository = facultyCourseRepository;
        this.courseRepository = courseRepository;
    }

    public List<CourseResponse> getFacultyCourses(String email) {

        // Find the faculty member using their email
        Employee faculty = employeeRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Faculty member not found"));

        // Find all courses assigned to this faculty member
        List<FacultyCourse> facultyCourses =
                facultyCourseRepository.findByFaculty(faculty.getEmployeeId());

        // Convert the course entities into DTOs
        return facultyCourses.stream()
                .map(facultyCourse -> {

                    Course course = courseRepository.findById(
                            facultyCourse.getCourseId()
                    ).orElseThrow(() ->
                            new IllegalArgumentException("Course not found"));

                    return new CourseResponse(
                            course.getCourseId(),
                            course.getCourseCode(),
                            course.getName(),
                            course.getCredits()
                    );
                })
                .toList();
    }
}
