package com.swastik.StreamSelectionSystem.repository;

import com.swastik.StreamSelectionSystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByEmail(String email);
// select * from student where email=?

    Optional<Student> findByPhone(String phone);
// select * from student where phone=?

}
