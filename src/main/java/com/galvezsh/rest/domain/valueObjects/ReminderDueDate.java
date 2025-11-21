package com.galvezsh.rest.domain.valueObjects;

import java.time.LocalDateTime;
import java.util.Objects;

public record ReminderDueDate( LocalDateTime value ) {

    public ReminderDueDate {
        Objects.requireNonNull( value, "Due date cannot be null" );
    }

    public boolean isExpired() {
        return value.isBefore( LocalDateTime.now() );
    }
}
