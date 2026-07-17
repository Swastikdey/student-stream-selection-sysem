package com.swastik.StreamSelectionSystem.repository;

import com.swastik.StreamSelectionSystem.model.Board;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardRepository  extends JpaRepository<Board, Long> {
}
