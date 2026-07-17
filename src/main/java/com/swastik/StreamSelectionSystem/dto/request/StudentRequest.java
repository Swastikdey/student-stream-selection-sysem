package com.swastik.StreamSelectionSystem.dto.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class StudentRequest {

    private String name;

    private LocalDate dob;

    private String email;

    private String phone;

    private String schoolName;

    private String rollNo;

    private Long boardId;
}
