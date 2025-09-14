package com.rcoem.sms.application.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseDetails {
    private Long id;               // Match type with entity
    private String courseName;     // Use camelCase
    private String description;
}
