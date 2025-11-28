package com.integration.provadormagico.infra.tryon;

import com.integration.provadormagico.core.tryon.TryOnHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TryOnHistoryRepository extends JpaRepository<TryOnHistory, Long> {
    List<TryOnHistory> findByUserId(Long userId);
}
