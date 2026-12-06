
package com.esd.academic_erp.repository;

import com.esd.academic_erp.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRepository
        extends JpaRepository<Course, Integer> {

    Optional<Course> findByCourseCode(String courseCode);
}
