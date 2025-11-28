package com.integration.provadormagico.infra.tryon.dto.response;
import java.time.LocalDateTime;

public record TryOnHistoryResponse(
                                   Long id,
                                   String imageUrl,
                                   LocalDateTime createdAt
) {
}