package com.galvezsh.rest.infrastructure.adapters.in.rest.dto;

import com.galvezsh.rest.domain.model.ReminderStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record UpdateReminderRequest(
        @NotBlank(message = "Title is required")
        @Size(max = 120, message = "Title too long")
        String title,

        @Size(max = 500, message = "Description too long")
        String description,

        @NotNull(message = "Due date is required")
        @Future(message = "Due date must be in the future")
        LocalDateTime dueDate,

        @NotNull(message = "Status is required")
        ReminderStatus status
) {}
