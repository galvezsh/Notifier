package com.galvezsh.rest.application.ports.in;

import com.galvezsh.rest.domain.model.ReminderModel;
import com.galvezsh.rest.domain.model.ReminderStatus;

import java.util.List;
import java.util.Optional;

public interface ReminderUseCases {

    /**
     * Retrieves all reminders available in the system.
     *
     * <p>This method represents the use case for listing every existing reminder,
     * without applying any filters.</p>
     *
     * @return a list of all {@link ReminderModel} entries.
     */
    List<ReminderModel> getAll();

    /**
     * Retrieves reminders filtered by a specific status.
     *
     * <p>This use case allows clients to obtain only those reminders that match
     * a certain {@link ReminderStatus}.</p>
     *
     * @param status the status used to filter reminders.
     * @return a list of matching {@link ReminderModel} entries.
     */
    List<ReminderModel> getAllByStatus( ReminderStatus status );

    /**
     * Retrieves a single reminder identified by its ID.
     *
     * <p>Represents the use case of fetching the details of a specific reminder.</p>
     *
     * @param id the identifier of the reminder.
     * @return an {@link Optional} containing the found {@link ReminderModel},
     *         or empty if no reminder exists with that ID.
     */
    Optional<ReminderModel> getOne( Long id );

    /**
     * Creates a new reminder in the system.
     *
     * <p>This use case handles validation and processing of new reminder creation.</p>
     *
     * @param request the reminder to create.
     * @return the created {@link ReminderModel} including its generated ID.
     */
    ReminderModel save( ReminderModel request );

    /**
     * Updates an existing reminder using full replacement semantics.
     *
     * <p>This use case updates all modifiable fields of the reminder.</p>
     *
     * @param request the reminder containing updated fields (must include a valid ID).
     * @return an {@link Optional} with the updated reminder if found,
     *         otherwise empty.
     */
    Optional<ReminderModel> update( ReminderModel request );

    /**
     * Applies a partial update to an existing reminder.
     *
     * <p>Typically used for lightweight state changes, such as updating the
     * {@link ReminderStatus} without modifying other fields.</p>
     *
     * @param id the reminder identifier.
     * @param status the new status value to assign.
     * @return an {@link Optional} containing the updated {@link ReminderModel} if found,
     *         otherwise empty.
     */
    Optional<ReminderModel> patch( Long id, ReminderStatus status );

    /**
     * Deletes a reminder from the system.
     *
     * <p>This use case removes the reminder and performs necessary validation
     * or business rule checks before deleting.</p>
     *
     * @param id the identifier of the reminder to delete.
     * @return {@code true} if the reminder was successfully deleted,
     *         {@code false} if no reminder with that ID exists.
     */
    boolean delete( Long id );
}
