package com.example.demo.service;

import com.example.demo.repository.teacher.LastRunCodeRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class CleanupService {

    private final LastRunCodeRepository repo;

    public CleanupService(LastRunCodeRepository repo) {
        this.repo = repo;
    }

    // Runs every night at 3 AM
    @Scheduled(cron = "0 0 3 * * *")
    public void cleanupOldDrafts() {
        LocalDateTime oneWeekAgo = LocalDateTime.now().minusDays(7);
        repo.findAll().stream()
                .filter(d -> d.getLastUpdated().isBefore(oneWeekAgo))
                .forEach(repo::delete);
        System.out.println("🧹 Cleaned up old drafts older than 7 days.");
    }
}
