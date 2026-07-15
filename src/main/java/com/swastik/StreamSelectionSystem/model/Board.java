package com.swastik.StreamSelectionSystem.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "board")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Board {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "best_subjects")
    private Integer bestSubjects;

    @Column(name = "total_subjects")
    private Integer totalSubjects;
}