package com.galvezsh.rest.infrastructure.adapters.in.rest;

import com.galvezsh.rest.application.ports.in.ReminderUseCases;
import com.galvezsh.rest.domain.model.ReminderModel;
import com.galvezsh.rest.domain.model.ReminderStatus;
import com.galvezsh.rest.infrastructure.adapters.in.rest.dto.CreateReminderRequest;
import com.galvezsh.rest.infrastructure.adapters.in.rest.dto.PatchReminderRequest;
import com.galvezsh.rest.infrastructure.adapters.in.rest.dto.ReminderResponse;
import com.galvezsh.rest.infrastructure.adapters.in.rest.dto.UpdateReminderRequest;
import com.galvezsh.rest.infrastructure.mappers.ReminderMapper;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;

import java.util.List;
import java.util.Optional;

@Path("/api/reminders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReminderController {

    @Inject
    private ReminderUseCases reminderUseCases;


    /**
     * Handles HTTP GET requests to retrieve all reminders, optionally filtered by status.
     *
     * <p>If the {@code status} query parameter is provided, only reminders matching
     * that status will be returned. Otherwise, all reminders are fetched.</p>
     *
     * @param status optional filter to retrieve reminders by a specific {@link ReminderStatus}.
     * @return HTTP 200 OK with a list of {@link ReminderResponse}.
     */
    @GET
    @Operation(summary = "List all reminders with optional filters")
    @APIResponse(responseCode = "200", description = "List of reminders")
    public Response getAll(
            @QueryParam("status") ReminderStatus status
    ) {
        List<ReminderModel> reminders;

        if ( status != null )
            reminders = reminderUseCases.getAllByStatus( status );
        else
            reminders = reminderUseCases.getAll();

        // Mapping the objects
        List<ReminderResponse> responseList = reminders
                .stream()
                .map( ReminderMapper::toResponse )
                .toList();

        return Response.ok( responseList ).build();
    }

    /**
     * Handles HTTP GET requests to retrieve a specific reminder by its ID.
     *
     * <p>If the reminder exists, its details are returned. Otherwise, a 404 response is sent.</p>
     *
     * @param id the identifier of the reminder to retrieve.
     * @return HTTP 200 OK with the reminder, or 404 NOT FOUND if it does not exist.
     */
    @GET
    @Path("/{id}")
    @Operation(summary = "Get reminder by ID")
    @APIResponses({
            @APIResponse(responseCode = "200", description = "Reminder found"),
            @APIResponse(responseCode = "404", description = "Reminder not found")
    })
    public Response getOne(
            @PathParam("id") Long id
    ) {
        Optional<ReminderModel> reminderOpt = reminderUseCases.getOne( id );

        if ( reminderOpt.isEmpty() ) {
            return Response.status( Response.Status.NOT_FOUND ).build();
        }

        ReminderResponse response = ReminderMapper.toResponse( reminderOpt.get() );

        return Response.ok( response ).build();
    }

    /**
     * Handles HTTP POST requests for creating a new reminder.
     *
     * <p>The incoming request is validated, mapped to the domain model, and then passed to
     * the use case for persistence.</p>
     *
     * @param request the validated request body containing reminder data.
     * @return HTTP 201 CREATED with the created {@link ReminderResponse}.
     */
    @POST
    @Operation(summary = "Create a new reminder")
    @APIResponses({
            @APIResponse(responseCode = "201", description = "Reminder created")
    })
    public Response create( @Valid CreateReminderRequest request ) {

        // Map the Request to Model
        ReminderModel reminderModel = ReminderMapper.toDomain( request );

        ReminderModel created = reminderUseCases.save( reminderModel );

        // Remap again
        ReminderResponse response = ReminderMapper.toResponse( created );

        return Response.status( Response.Status.CREATED ).entity( response ).build();
    }


    /**
     * Handles HTTP PUT requests for fully updating an existing reminder.
     *
     * <p>This operation requires all modifiable fields to be provided. If the reminder
     * does not exist, a 404 response is returned.</p>
     *
     * @param id the identifier of the reminder to update.
     * @param request the validated request containing full updated reminder data.
     * @return HTTP 200 OK with the updated reminder, or 404 NOT FOUND if not found.
     */
    @PUT
    @Path("/{id}")
    @Operation(summary = "Update an existing reminder fully")
    @APIResponses({
            @APIResponse(responseCode = "200", description = "Reminder updated"),
            @APIResponse(responseCode = "404", description = "Reminder not found")
    })
    public Response update(
            @PathParam("id") Long id,
            @Valid UpdateReminderRequest request
    ) {

        // Map the request to model
        ReminderModel reminderModel = ReminderMapper.toDomain( request );
        reminderModel.setId( id ); // Set the ID into the model

        // Check the model in the db
        Optional<ReminderModel> updated = reminderUseCases.update( reminderModel );

        if ( updated.isEmpty() )
            return Response.status( Response.Status.NOT_FOUND ).build();

        // Remap again
        ReminderResponse response = ReminderMapper.toResponse( updated.get() );

        return Response.ok( response ).build();
    }

    /**
     * Handles HTTP PATCH requests to update only the status of a reminder.
     *
     * <p>This is a lightweight partial update operation, ideal for marking reminders
     * as completed, cancelled, or pending.</p>
     *
     * @param id the identifier of the reminder to update.
     * @param request the validated request containing only the new status.
     * @return HTTP 200 OK with the updated reminder, or 404 NOT FOUND if not found.
     */
    @PATCH
    @Path("/{id}/status")
    @Operation(summary = "Update reminder status")
    @APIResponses({
            @APIResponse(responseCode = "200", description = "Status updated"),
            @APIResponse(responseCode = "404", description = "Reminder not found")
    })
    public Response patchStatus(
            @PathParam("id") Long id,
            @Valid PatchReminderRequest request
    ) {

        // Check the reminder in the db
        Optional<ReminderModel> updated = reminderUseCases.patch( id, request.status() );

        if ( updated.isEmpty() )
            return Response.status( Response.Status.NOT_FOUND ).build();

        // Map the domain to response
        ReminderResponse response = ReminderMapper.toResponse( updated.get() );

        return Response.ok( response ).build();
    }

    /**
     * Handles HTTP DELETE requests to remove a reminder by its ID.
     *
     * <p>If the reminder exists, it is deleted. Otherwise, a 404 response is returned.</p>
     *
     * @param id the identifier of the reminder to delete.
     * @return HTTP 204 NO CONTENT if deleted, or 404 NOT FOUND if not found.
     */
    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete reminder by ID")
    @APIResponses({
            @APIResponse(responseCode = "204", description = "Reminder deleted"),
            @APIResponse(responseCode = "404", description = "Reminder not found")
    })
    public Response delete(
            @PathParam("id") Long id
    ) {
        // If deleted
        if ( reminderUseCases.delete( id ) )
            return Response.noContent().build();
        else
            return Response.status( Response.Status.NOT_FOUND ).build();
    }

}
