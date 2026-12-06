
package com.esd.academic_erp.repository;

import com.esd.academic_erp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository
        extends JpaRepository<Student, Integer> {

    Optional<Student> findByRollNumber(String rollNumber);

    Optional<Student> findByEmail(String email);
}
