package com.example.demo.dto;

import lombok.Data;

@Data
public class LastRunCodeDTO {
    private Long studentId;
    private Long questionId;
    private String language;
    private String source;
}
