
package com.esd.academic_erp.repository;

import com.esd.academic_erp.entity.FacultyCourse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacultyCourseRepository
        extends JpaRepository<FacultyCourse, Integer> {

    List<FacultyCourse> findByFaculty(Integer faculty);
}
