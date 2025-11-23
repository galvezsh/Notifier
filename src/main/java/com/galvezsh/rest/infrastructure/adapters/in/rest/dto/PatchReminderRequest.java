package com.galvezsh.rest.infrastructure.adapters.in.rest.dto;

import com.galvezsh.rest.domain.model.ReminderStatus;

public record PatchReminderRequest( ReminderStatus status ) {}
