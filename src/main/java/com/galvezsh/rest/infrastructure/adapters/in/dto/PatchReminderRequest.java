package com.galvezsh.rest.infrastructure.adapters.in.dto;

import com.galvezsh.rest.domain.model.ReminderStatus;

public record PatchReminderRequest( ReminderStatus status ) {}
