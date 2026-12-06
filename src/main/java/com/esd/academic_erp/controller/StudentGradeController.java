
package com.esd.academic_erp.controller;

import com.esd.academic_erp.dto.StudentGradeResponse;
import com.esd.academic_erp.dto.AssignGradeRequest;
import com.esd.academic_erp.dto.BulkGradeRequest;
import com.esd.academic_erp.service.StudentGradeService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/faculty/courses")
public class StudentGradeController {

    private final StudentGradeService studentGradeService;

    public StudentGradeController(
            StudentGradeService studentGradeService) {

        this.studentGradeService = studentGradeService;
    }

    // Get all students enrolled in a selected course
    @GetMapping("/{courseId}/students")
    public ResponseEntity<List<StudentGradeResponse>> getCourseStudents(
            @PathVariable Integer courseId,
            Principal principal) {

        List<StudentGradeResponse> students =
                studentGradeService.getCourseStudents(
                        principal.getName(),
                        courseId
                );

        return ResponseEntity.ok(students);
    }

    // Assign grade to one student
    @PutMapping("/{courseId}/students/{studentId}/grade")
    public ResponseEntity<Void> assignGrade(
            @PathVariable Integer courseId,
            @PathVariable Integer studentId,
            @Valid @RequestBody AssignGradeRequest request,
            Principal principal) {

        studentGradeService.assignGrade(
                principal.getName(),
                courseId,
                studentId,
                request
        );

        return ResponseEntity.noContent().build();
    }

    // Assign the same grade to multiple students
    @PutMapping("/{courseId}/grades")
    public ResponseEntity<Void> assignBulkGrades(
            @PathVariable Integer courseId,
            @Valid @RequestBody BulkGradeRequest request,
            Principal principal) {

        studentGradeService.assignBulkGrades(
                principal.getName(),
                courseId,
                request
        );

        return ResponseEntity.noContent().build();
    }
}
