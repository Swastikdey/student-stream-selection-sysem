package com.swastik.StreamSelectionSystem.service;

import com.swastik.StreamSelectionSystem.model.Marks;
import com.swastik.StreamSelectionSystem.model.Student;
import com.swastik.StreamSelectionSystem.repository.MarksRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarksService {
    private final MarksRepository marksRepository;

    public MarksService(MarksRepository marksRepository) {
        this.marksRepository = marksRepository;
    }

    public List<Marks> saveMarks(List<Marks> marks) {
        return marksRepository.saveAll(marks);
    }

    public List<Marks> getStudentMarks(Student student) {
        return marksRepository.findByStudent(student);
    }
}
