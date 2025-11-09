package com.example.demo.repository.teacher;

import com.example.demo.entity.teacher.LastRunCode;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LastRunCodeRepository extends JpaRepository<LastRunCode, Long> {
    Optional<LastRunCode> findByStudentIdAndQuestionIdAndLanguage(Long studentId, Long questionId, String language);
}
