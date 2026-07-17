package com.swastik.StreamSelectionSystem.service;

import com.swastik.StreamSelectionSystem.model.Board;
import com.swastik.StreamSelectionSystem.model.Subject;
import com.swastik.StreamSelectionSystem.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {
    private final SubjectRepository subjectRepository;
    private final BoardService boardService;

    public SubjectService(SubjectRepository subjectRepository,
                          BoardService boardService) {
        this.subjectRepository = subjectRepository;
        this.boardService = boardService;
    }
    public List<Subject> getSubjectsByBoard(Long boardId) {

        Board board = boardService.getBoardById(boardId);

        return subjectRepository.findByBoard(board);
    }
}
