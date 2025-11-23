package com.galvezsh.rest.infrastructure.adapters.in.rest.dto;

import com.galvezsh.rest.domain.model.ReminderStatus;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ReminderResponse(
        Long id,
        String title,
        String description,
        LocalDateTime dueDate,
        LocalDateTime createdAt,
        LocalDateTime modifiedAt,
        ReminderStatus status
) {}
