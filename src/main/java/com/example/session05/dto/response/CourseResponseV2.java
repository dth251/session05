package com.example.session05.dto.response;

import com.example.session05.entity.CourseStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CourseResponseV2 {
    private Long id;
    private String title;
    private CourseStatus status;
}