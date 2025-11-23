package com.galvezsh.rest.infrastructure.adapters.in.rest.dto;

import java.time.LocalDateTime;

public record CreateReminderRequest(
        String title,
        String description,
        LocalDateTime dueDate
) {}
