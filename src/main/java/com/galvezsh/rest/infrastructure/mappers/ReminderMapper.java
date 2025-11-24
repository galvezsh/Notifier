package com.galvezsh.rest.infrastructure.mappers;

import com.galvezsh.rest.domain.model.ReminderModel;
import com.galvezsh.rest.domain.valueObjects.ReminderDescription;
import com.galvezsh.rest.domain.valueObjects.ReminderDueDate;
import com.galvezsh.rest.domain.valueObjects.ReminderTitle;
import com.galvezsh.rest.infrastructure.adapters.in.rest.dto.CreateReminderRequest;
import com.galvezsh.rest.infrastructure.adapters.in.rest.dto.ReminderResponse;
import com.galvezsh.rest.infrastructure.adapters.in.rest.dto.UpdateReminderRequest;
import com.galvezsh.rest.infrastructure.adapters.out.persistence.entity.ReminderEntity;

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
    public static ReminderResponse toResponse( ReminderModel model ) {
        return new ReminderResponse(
                model.getId(),
                model.getTitle().value(),
                model.getDescription() != null ? model.getDescription().value() : null,
                model.getDueDate().value(),
                model.getCreatedAt(),
                model.getModifiedAt(),
                model.getStatus()
        );
    }

    // --------------------------
    // Domain → Entity
    // --------------------------
    public static ReminderEntity toEntity( ReminderModel model ) {
        return new ReminderEntity(
                model.getId(),
                model.getTitle().value(),
                model.getDescription() != null ? model.getDescription().value() : null,
                model.getDueDate().value(),
                model.getCreatedAt(),
                model.getModifiedAt(),
                model.getStatus()
        );
    }

    // --------------------------
    // Entity → Domain
    // --------------------------
    public static ReminderModel toDomain(ReminderEntity entity) {
        return new ReminderModel(
                entity.getId(),
                new ReminderTitle( entity.getTitle() ),
                entity.getDescription() != null ? new ReminderDescription( entity.getDescription() ) : null,
                new ReminderDueDate( entity.getDueDate() ),
                entity.getCreatedAt(),
                entity.getModifiedAt(),
                entity.getStatus()
        );
    }
}
