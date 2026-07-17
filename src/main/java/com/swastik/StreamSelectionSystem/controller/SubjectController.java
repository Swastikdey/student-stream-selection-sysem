package com.swastik.StreamSelectionSystem.controller;

import com.swastik.StreamSelectionSystem.model.Subject;
import com.swastik.StreamSelectionSystem.service.SubjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin(origins = "http://localhost:3000")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @GetMapping("/board/{boardId}")
    public List<Subject> getSubjects(@PathVariable Long boardId) {
        return subjectService.getSubjectsByBoard(boardId);
    }
}