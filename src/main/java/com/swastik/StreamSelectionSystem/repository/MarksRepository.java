package com.swastik.StreamSelectionSystem.repository;

import com.swastik.StreamSelectionSystem.model.Marks;
import com.swastik.StreamSelectionSystem.model.MarksId;
import com.swastik.StreamSelectionSystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarksRepository extends JpaRepository<Marks, MarksId> {
    List<Marks> findByStudent(Student student);
}
