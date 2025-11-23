package com.galvezsh.rest.infrastructure.adapters.in.rest.dto;

import com.galvezsh.rest.domain.model.ReminderStatus;

import java.time.LocalDateTime;

public record UpdateReminderRequest(
        String title,
        String description,
        LocalDateTime dueDate,
        ReminderStatus status
) {}
