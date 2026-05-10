package com.growthlens.repository;

import com.growthlens.model.DailyJournal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface JournalRepository extends JpaRepository<DailyJournal, Long> {
    List<DailyJournal> findByUserIdOrderByCreatedAtDesc(Long userId);
}
