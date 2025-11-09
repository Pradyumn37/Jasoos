package com.example.demo.service;

import com.example.demo.dto.LastRunCodeDTO;
import com.example.demo.entity.teacher.LastRunCode;
import com.example.demo.repository.teacher.LastRunCodeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class LastRunCodeService {

    private final LastRunCodeRepository repo;

    public LastRunCodeService(LastRunCodeRepository repo) {
        this.repo = repo;
    }

    public void saveOrUpdate(LastRunCodeDTO dto) {
        Optional<LastRunCode> existing = repo.findByStudentIdAndQuestionIdAndLanguage(
                dto.getStudentId(), dto.getQuestionId(), dto.getLanguage()
        );

        LastRunCode code = existing.orElseGet(LastRunCode::new);
        code.setStudentId(dto.getStudentId());
        code.setQuestionId(dto.getQuestionId());
        code.setLanguage(dto.getLanguage());
        code.setSource(dto.getSource());
        code.setLastUpdated(LocalDateTime.now());

        repo.save(code);
    }

    public LastRunCodeDTO getLastCode(Long studentId, Long questionId, String language) {
        return repo.findByStudentIdAndQuestionIdAndLanguage(studentId, questionId, language)
                .map(lr -> {
                    LastRunCodeDTO dto = new LastRunCodeDTO();
                    dto.setStudentId(lr.getStudentId());
                    dto.setQuestionId(lr.getQuestionId());
                    dto.setLanguage(lr.getLanguage());
                    dto.setSource(lr.getSource());
                    return dto;
                })
                .orElse(null);
    }
}
