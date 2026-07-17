package com.swastik.StreamSelectionSystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StreamApplicationResponse {

    private boolean paymentRequired;

    private Double amount;

    private String message;
}