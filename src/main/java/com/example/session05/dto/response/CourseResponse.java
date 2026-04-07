package com.example.session05.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CourseResponse {
    private Long id;
    private String title;
    private String courseStatus;
    private Long instructorId;
    private String instructorName;
}
