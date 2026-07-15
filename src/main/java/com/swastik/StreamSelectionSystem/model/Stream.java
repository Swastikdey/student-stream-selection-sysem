package com.swastik.StreamSelectionSystem.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stream")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Stream {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "min_percentage")
    private Double minPercentage;
}