
package com.esd.academic_erp.repository;

import com.esd.academic_erp.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GradeRepository
        extends JpaRepository<Grade, Integer> {

    Optional<Grade> findByLetterGrade(String letterGrade);
}
