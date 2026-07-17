package com.swastik.StreamSelectionSystem.repository;



import com.swastik.StreamSelectionSystem.model.Board;
import com.swastik.StreamSelectionSystem.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {

    List<Subject> findByBoard(Board board);

}