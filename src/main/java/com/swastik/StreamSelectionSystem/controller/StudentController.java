package com.swastik.StreamSelectionSystem.controller;

import com.swastik.StreamSelectionSystem.dto.request.StudentRequest;
import com.swastik.StreamSelectionSystem.dto.response.StudentResponse;
import com.swastik.StreamSelectionSystem.model.Board;
import com.swastik.StreamSelectionSystem.model.Student;
import com.swastik.StreamSelectionSystem.service.BoardService;
import com.swastik.StreamSelectionSystem.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    private final StudentService studentService;
    private final BoardService boardService;

    public StudentController(StudentService studentService,
                             BoardService boardService) {

        this.studentService = studentService;
        this.boardService = boardService;
    }

    @PostMapping
    public StudentResponse registerStudent(
            @RequestBody StudentRequest request) {

        Board board = boardService.getBoardById(request.getBoardId());

        Student student = new Student();

        student.setName(request.getName());
        student.setDob(request.getDob());
        student.setEmail(request.getEmail());
        student.setPhone(request.getPhone());
        student.setSchoolName(request.getSchoolName());
        student.setRollNo(request.getRollNo());
        student.setBoard(board);

        Student saved = studentService.saveStudent(student);

        return new StudentResponse(
                saved.getId(),
                "Student Registered Successfully"
        );
    }
}
