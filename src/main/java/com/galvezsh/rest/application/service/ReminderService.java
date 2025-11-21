package com.galvezsh.rest.application.service;

import com.galvezsh.rest.application.ports.in.ReminderUseCases;
import com.galvezsh.rest.application.ports.out.ReminderRepositoryPort;
import com.galvezsh.rest.domain.model.ReminderModel;
import com.galvezsh.rest.domain.model.ReminderStatus;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;

public class ReminderService implements ReminderUseCases {

    private ReminderRepositoryPort reminderRepositoryPort;

    @Inject
    public ReminderService( ReminderRepositoryPort reminderRepositoryPort ) {
        this.reminderRepositoryPort = reminderRepositoryPort;
    }

    /**
     * @return
     */
    @Override
    public List<ReminderModel> getAll() {
        return List.of();
    }

    /**
     * @param status
     * @return
     */
    @Override
    public List<ReminderModel> getAllByStatus( ReminderStatus status ) {
        return List.of();
    }

    /**
     * @param id
     * @return
     */
    @Override
    public Optional<ReminderModel> getReminderById( Long id ) {
        return Optional.empty();
    }

    /**
     * @param request
     * @return
     */
    @Override
    public ReminderModel createReminder( ReminderModel request ) {
        return null;
    }

    /**
     * @param request
     * @return
     */
    @Override
    public Optional<ReminderModel> updateReminder( ReminderModel request ) {
        return Optional.empty();
    }

    /**
     * @param id
     * @param status
     * @return
     */
    @Override
    public Optional<ReminderModel> patchReminder( Long id, ReminderStatus status ) {
        return Optional.empty();
    }

    /**
     * @param id
     * @return
     */
    @Override
    public boolean deleteReminder( Long id ) {
        return false;
    }
}
