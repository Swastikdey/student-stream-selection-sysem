package com.swastik.StreamSelectionSystem.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class MarksRequest {
// list of SubjectMarkRequest
    private List<SubjectMarkRequest> marks;
}
