package com.galvezsh.notifier.valueObjects;

public record ReminderDescription(String value) {

    public ReminderDescription {

        if (value != null && value.length() > 500)
            throw new IllegalArgumentException("Description too long");
    }
}
