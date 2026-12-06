
package com.esd.academic_erp.controller;

import com.esd.academic_erp.dto.CourseResponse;
import com.esd.academic_erp.service.FacultyService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/faculty")
public class FacultyController {

    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    // Get courses assigned to the logged-in faculty member
    @GetMapping("/courses")
    public ResponseEntity<List<CourseResponse>> getFacultyCourses(
            Principal principal) {

        List<CourseResponse> courses =
                facultyService.getFacultyCourses(principal.getName());

        return ResponseEntity.ok(courses);
    }
}
