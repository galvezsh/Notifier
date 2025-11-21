package com.galvezsh.rest.application.ports.out;

import com.galvezsh.rest.domain.model.ReminderModel;
import com.galvezsh.rest.domain.model.ReminderStatus;

import java.util.List;
import java.util.Optional;

public interface ReminderRepositoryPort {

    List<ReminderModel> getAll();

    List<ReminderModel> getAllByStatus(ReminderStatus status );

    Optional<ReminderModel> getReminderById(Long id );

    ReminderModel createReminder( ReminderModel request );

    Optional<ReminderModel> updateReminder( ReminderModel request );

    Optional<ReminderModel> patchReminder( Long id, ReminderStatus status );

    boolean deleteReminder( Long id );
}
