
package com.esd.academic_erp.service;

import com.esd.academic_erp.dto.GradeOptionResponse;
import com.esd.academic_erp.entity.Grade;
import com.esd.academic_erp.repository.GradeRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeService {

    private final GradeRepository gradeRepository;

    public GradeService(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    public List<GradeOptionResponse> getAllGrades() {

        List<Grade> grades = gradeRepository.findAll();

        return grades.stream()
                .map(grade -> new GradeOptionResponse(
                        grade.getGradeId(),
                        grade.getLetterGrade(),
                        grade.getGradePoints() == null
                                ? null
                                : grade.getGradePoints().doubleValue(),
                        grade.getComment()
                ))
                .toList();
    }
}
