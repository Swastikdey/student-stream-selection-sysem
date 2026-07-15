package com.swastik.StreamSelectionSystem.model;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class MarksId implements Serializable {

    private Long studentId;

    private Long subjectId;
}