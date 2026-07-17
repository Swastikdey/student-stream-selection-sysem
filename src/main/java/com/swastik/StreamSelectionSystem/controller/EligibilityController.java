package com.swastik.StreamSelectionSystem.controller;

import com.swastik.StreamSelectionSystem.dto.response.EligibilityResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eligibility")
@CrossOrigin(origins = "http://localhost:3000")
public class EligibilityController {

    @GetMapping("/{studentId}")
    public EligibilityResponse getEligibility(
            @PathVariable Long studentId) {

        return new EligibilityResponse(
                87.6,
                List.of("Science", "Commerce")
        );
    }
}