package com.swastik.StreamSelectionSystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class EligibilityResponse {

    private Double percentage;

    private List<String> eligibleStreams;
}
