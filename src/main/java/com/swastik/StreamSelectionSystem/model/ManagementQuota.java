package com.swastik.StreamSelectionSystem.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "management_quota")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ManagementQuota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "eligible_stream_id")
    private Stream eligibleStream;

    @ManyToOne
    @JoinColumn(name = "wanted_stream_id")
    private Stream wantedStream;

    private Double amount;

    private String status;
}