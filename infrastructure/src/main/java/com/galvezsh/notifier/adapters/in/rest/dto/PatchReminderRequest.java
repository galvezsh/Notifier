package com.galvezsh.notifier.adapters.in.rest.dto;

import com.galvezsh.notifier.model.ReminderStatus;
import jakarta.validation.constraints.NotNull;

public record PatchReminderRequest(
                @NotNull(message = "Due date is required")
                // @Future(message = "Due date must be in the future")
                ReminderStatus status) {
}
