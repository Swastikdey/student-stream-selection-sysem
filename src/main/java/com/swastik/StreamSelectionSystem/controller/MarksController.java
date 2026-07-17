package com.swastik.StreamSelectionSystem.controller;

import com.swastik.StreamSelectionSystem.dto.response.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/marks")
@CrossOrigin(origins = "http://localhost:3000")
public class MarksController {

    @PostMapping("/{studentId}")
    public ApiResponse saveMarks(
            @PathVariable Long studentId) {

        return new ApiResponse(
                true,
                "Marks Saved Successfully"
        );
    }
}