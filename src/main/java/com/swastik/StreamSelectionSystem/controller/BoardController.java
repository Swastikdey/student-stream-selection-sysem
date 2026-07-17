package com.swastik.StreamSelectionSystem.controller;

import com.swastik.StreamSelectionSystem.model.Board;
import com.swastik.StreamSelectionSystem.service.BoardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
@CrossOrigin(origins = "http://localhost:3000")
public class BoardController {

    private final BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @GetMapping
    public List<Board> getBoards() {
        return boardService.getAllBoards();
    }
}
