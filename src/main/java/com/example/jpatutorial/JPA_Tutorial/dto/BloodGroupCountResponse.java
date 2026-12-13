package com.example.jpatutorial.JPA_Tutorial.dto;

import com.example.jpatutorial.JPA_Tutorial.entities.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupCountResponse {
    private BloodGroupType bloodGroup;
    private Long count;
}
