package com.example.demo.controller;

import com.example.demo.dto.LastRunCodeDTO;
import com.example.demo.service.LastRunCodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/code")
public class LastRunCodeController {

    private final LastRunCodeService service;

    public LastRunCodeController(LastRunCodeService service) {
        this.service = service;
    }

    // Save or update draft
    @PostMapping("/save-draft")
    public ResponseEntity<Void> saveDraft(@RequestBody LastRunCodeDTO dto) {
        service.saveOrUpdate(dto);
        return ResponseEntity.ok().build();
    }

    // Get last saved code
    @GetMapping("/get-draft")
    public ResponseEntity<LastRunCodeDTO> getDraft(
            @RequestParam Long studentId,
            @RequestParam Long questionId,
            @RequestParam String language) {

        LastRunCodeDTO dto = service.getLastCode(studentId, questionId, language);
        if (dto == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(dto);
    }
}
