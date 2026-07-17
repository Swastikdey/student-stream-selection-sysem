package com.swastik.StreamSelectionSystem.controller;

import com.swastik.StreamSelectionSystem.dto.request.PaymentRequest;
import com.swastik.StreamSelectionSystem.dto.response.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {

    @PostMapping
    public ApiResponse pay(
            @RequestBody PaymentRequest request) {

        return new ApiResponse(
                true,
                "Payment Successful"
        );
    }
}
