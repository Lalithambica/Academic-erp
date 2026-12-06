
package com.esd.academic_erp.controller;

import com.esd.academic_erp.dto.GradeOptionResponse;
import com.esd.academic_erp.service.GradeService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    private final GradeService gradeService;

    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    // Get all available grades
    @GetMapping
    public ResponseEntity<List<GradeOptionResponse>> getAllGrades() {

        List<GradeOptionResponse> grades =
                gradeService.getAllGrades();

        return ResponseEntity.ok(grades);
    }
}
