package com.swastik.StreamSelectionSystem.dto.request;

import lombok.Data;

@Data
public class SubjectMarkRequest {

    private Long subjectId;

    private Integer marks;

    private Boolean recheck;
}