package com.galvezsh.rest.infrastructure.mappers;

import com.galvezsh.rest.domain.model.ReminderModel;
import com.galvezsh.rest.domain.valueObjects.ReminderDescription;
import com.galvezsh.rest.domain.valueObjects.ReminderDueDate;
import com.galvezsh.rest.domain.valueObjects.ReminderTitle;
import com.galvezsh.rest.infrastructure.adapters.in.dto.CreateReminderRequest;
import com.galvezsh.rest.infrastructure.adapters.in.dto.ReminderResponse;
import com.galvezsh.rest.infrastructure.adapters.in.dto.UpdateReminderRequest;

public class ReminderMapper {

    // --------------------------
    // Request → Domain
    // --------------------------
    public static ReminderModel toDomain( CreateReminderRequest request ) {
        return new ReminderModel(
                new ReminderTitle( request.title() ),
                new ReminderDescription( request.description() ),
                new ReminderDueDate( request.dueDate() )
        );
    }

    public static ReminderModel toDomain( UpdateReminderRequest request ) {
        return new ReminderModel(
                new ReminderTitle( request.title() ),
                new ReminderDescription( request.description() ),
                new ReminderDueDate( request.dueDate() ),
                request.status()
        );
    }

    // --------------------------
    // Domain → Response
    // --------------------------
    public static ReminderResponse toResponse(ReminderModel model) {
        return new ReminderResponse(
                model.getId(),
                model.getTitle().value(),
                model.getDescription() != null ? model.getDescription().value() : null,
                model.getDueDate().value(),
                model.getCreatedAt(),
                model.getUpdatedAt(),
                model.getStatus()
        );
    }
}
