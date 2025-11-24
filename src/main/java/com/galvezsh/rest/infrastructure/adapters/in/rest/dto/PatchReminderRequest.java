package com.galvezsh.rest.infrastructure.adapters.in.rest.dto;

import com.galvezsh.rest.domain.model.ReminderStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

public record PatchReminderRequest(
        @NotNull(message = "Due date is required")
        @Future(message = "Due date must be in the future")
        ReminderStatus status
) {}
