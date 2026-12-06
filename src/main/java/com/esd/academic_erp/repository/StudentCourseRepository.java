
package com.esd.academic_erp.repository;

import com.esd.academic_erp.entity.StudentCourse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentCourseRepository
        extends JpaRepository<StudentCourse, Integer> {

    List<StudentCourse> findByCourseId(Integer courseId);

    List<StudentCourse> findByStudentId(Integer studentId);

    List<StudentCourse> findByCourseIdAndStudentId(
            Integer courseId,
            Integer studentId
    );
}
