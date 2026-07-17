package com.swastik.StreamSelectionSystem.controller;

import com.swastik.StreamSelectionSystem.dto.request.StreamApplicationRequest;
import com.swastik.StreamSelectionSystem.dto.response.StreamApplicationResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/streams")
@CrossOrigin(origins = "http://localhost:3000")
public class StreamController {

    @PostMapping("/{studentId}")
    public StreamApplicationResponse apply(
            @PathVariable Long studentId,
            @RequestBody StreamApplicationRequest request) {

        return new StreamApplicationResponse(
                false,
                0.0,
                "Application Submitted Successfully"
        );
    }
}