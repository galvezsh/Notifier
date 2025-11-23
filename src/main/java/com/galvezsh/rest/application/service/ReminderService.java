package com.galvezsh.rest.application.service;

import com.galvezsh.rest.application.ports.in.ReminderUseCases;
import com.galvezsh.rest.application.ports.out.ReminderRepositoryPort;
import com.galvezsh.rest.domain.model.ReminderModel;
import com.galvezsh.rest.domain.model.ReminderStatus;
import jakarta.inject.Inject;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ReminderService implements ReminderUseCases {

    private final ReminderRepositoryPort reminderRepositoryPort;

    @Inject
    public ReminderService( ReminderRepositoryPort reminderRepositoryPort ) {
        this.reminderRepositoryPort = reminderRepositoryPort;
    }

    @Override
    public List<ReminderModel> getAll() {
        return reminderRepositoryPort.getAll();
    }

    @Override
    public List<ReminderModel> getAllByStatus( ReminderStatus status ) {
        return reminderRepositoryPort.getAllWithParameters( status );
    }

    @Override
    public Optional<ReminderModel> getOne( Long id ) {
        return reminderRepositoryPort.getOne( id );
    }

    @Override
    public ReminderModel save( ReminderModel request ) {

        request.setCreatedAt( LocalDateTime.now() );
        request.setModifiedAt( LocalDateTime.now() );

        return reminderRepositoryPort.save( request );
    }

    @Override
    public Optional<ReminderModel> update( ReminderModel request ) {

        request.setModifiedAt( LocalDateTime.now() );

        return reminderRepositoryPort.update( request );
    }

    @Override
    public Optional<ReminderModel> patch( Long id, ReminderStatus status ) {
        return reminderRepositoryPort.patch( id, status );
    }

    @Override
    public boolean delete(Long id ) {
        return reminderRepositoryPort.delete( id );
    }
}
