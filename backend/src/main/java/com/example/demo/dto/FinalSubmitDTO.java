package com.example.demo.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FinalSubmitDTO {

    private String name;
    private String email;
    private String batch;
    private Integer score;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private LocalDateTime submittedAt;

    private Long testId;
    private List<QuestionResultDTO> questionResults;
    private Integer tabSwitchCount;
    private Integer copyPasteAttempts;

    @Data
    @NoArgsConstructor
    public static class QuestionResultDTO {
        private Long questionId;
        private Boolean correct;
        private Integer attempts;
        private Object output;
        private List<TestCaseResult> results;
    }

    @Data
    @NoArgsConstructor
    public static class TestCaseResult {
        private String status; // "passed" or "failed"
        private String input;
        private String expectedOutput;
        private String actualOutput;

        public TestCaseResult(String status, String input, String expectedOutput, String actualOutput) {
            this.status = status;
            this.input = input;
            this.expectedOutput = expectedOutput;
            this.actualOutput = actualOutput;
        }
    }
}
