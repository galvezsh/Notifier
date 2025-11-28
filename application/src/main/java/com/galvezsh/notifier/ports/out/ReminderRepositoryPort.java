package com.galvezsh.notifier.ports.out;

import com.galvezsh.notifier.model.ReminderModel;
import com.galvezsh.notifier.model.ReminderStatus;

import java.util.List;
import java.util.Optional;

public interface ReminderRepositoryPort {

    /**
     * Retrieves all reminders stored in the system.
     *
     * @return a list of all existing {@link ReminderModel} entries.
     */
    List<ReminderModel> getAll();

    /**
     * Retrieves all reminders filtered by a specific status.
     *
     * @param status the status used to filter the reminders.
     * @return a list of {@link ReminderModel} whose status matches the provided
     *         value.
     */
    List<ReminderModel> getAllWithParameters(ReminderStatus status);

    /**
     * Retrieves a single reminder by its unique identifier.
     *
     * @param id the unique identifier of the reminder.
     * @return an {@link Optional} containing the {@link ReminderModel} if found,
     *         or an empty Optional if no record exists.
     */
    Optional<ReminderModel> getOne(Long id);

    /**
     * Creates and persists a new reminder in the system.
     *
     * @param request the reminder model that should be stored.
     * @return the newly created {@link ReminderModel}, including the generated ID.
     */
    ReminderModel save(ReminderModel request);

    /**
     * Updates an existing reminder with new data.
     *
     * @param request the model containing updated fields, including a valid ID.
     * @return an {@link Optional} containing the updated {@link ReminderModel} if
     *         it exists,
     *         or an empty Optional if no matching record is found.
     */
    Optional<ReminderModel> update(ReminderModel request);

    /**
     * Applies a partial update to an existing reminder.
     * In this specific case, only the status value is updated.
     *
     * @param id     the identifier of the reminder to modify.
     * @param status the new status to be applied.
     * @return an {@link Optional} containing the updated {@link ReminderModel} if
     *         it exists,
     *         or an empty Optional if no matching record is found.
     */
    Optional<ReminderModel> patch(Long id, ReminderStatus status);

    /**
     * Deletes a reminder from the system based on its identifier.
     *
     * @param id the identifier of the reminder to delete.
     * @return {@code true} if the deletion was successful,
     *         {@code false} if no record with the provided ID was found.
     */
    boolean delete(Long id);

}
