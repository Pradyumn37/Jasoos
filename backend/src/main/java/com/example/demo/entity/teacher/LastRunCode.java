package com.example.demo.entity.teacher;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "last_run_code", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"student_id", "question_id", "language"})
})
public class LastRunCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id", nullable = false)
    private Long studentId;

    @Column(name = "question_id", nullable = false)
    private Long questionId;

    @Column(nullable = false)
    private String language;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String source;

    private LocalDateTime lastUpdated = LocalDateTime.now();
}
