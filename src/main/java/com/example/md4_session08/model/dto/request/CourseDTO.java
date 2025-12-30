package com.example.md4_session08.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

public class CourseDTO {
    private String courseName;
    private Integer duration;
    private String description;
}
