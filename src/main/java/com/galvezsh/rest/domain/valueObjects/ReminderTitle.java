package com.galvezsh.rest.domain.valueObjects;

import java.util.Objects;

public record ReminderTitle( String value ) {

    public ReminderTitle {
        Objects.requireNonNull( value );

        if ( value.isBlank() )
            throw new IllegalArgumentException("Title cannot be blank");
        if ( value.length() > 120 )
            throw new IllegalArgumentException("Title is too long");
    }
}
