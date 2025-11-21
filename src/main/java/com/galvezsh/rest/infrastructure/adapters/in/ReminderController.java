package com.galvezsh.rest.infrastructure.adapters.in;

import com.galvezsh.rest.application.ports.in.ReminderUseCases;
import com.galvezsh.rest.domain.model.ReminderModel;
import com.galvezsh.rest.domain.model.ReminderStatus;
import com.galvezsh.rest.infrastructure.adapters.in.dto.CreateReminderRequest;
import com.galvezsh.rest.infrastructure.adapters.in.dto.PatchReminderRequest;
import com.galvezsh.rest.infrastructure.adapters.in.dto.ReminderResponse;
import com.galvezsh.rest.infrastructure.adapters.in.dto.UpdateReminderRequest;
import com.galvezsh.rest.infrastructure.mappers.ReminderMapper;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;

import java.util.List;
import java.util.Optional;

public class ReminderController {

    private final ReminderUseCases reminderUseCases;

    @Inject
    public ReminderController( ReminderUseCases reminderUseCases ) {
        this.reminderUseCases = reminderUseCases;
    }

    /**
     *
     * @param status
     * @return
     */
    @GET
    @Operation(summary = "List all reminders with optional filters")
    @APIResponse(responseCode = "200", description = "List of reminders")
    public Response getAll(
            @QueryParam("status") ReminderStatus status
    ) {
        List<ReminderModel> reminders = reminderUseCases.getAllByStatus( status );

        // Mapping the objects
        List<ReminderResponse> responseList = reminders
                .stream()
                .map( ReminderMapper::toResponse )
                .toList();

        return Response.ok( responseList ).build();
    }

    /**
     *
     * @param id
     * @return
     */
    @GET
    @Path("/{id}")
    @Operation(summary = "Get reminder by ID")
    @APIResponses({
            @APIResponse(responseCode = "200", description = "Reminder found"),
            @APIResponse(responseCode = "404", description = "Reminder not found")
    })
    public Response getById(
            @PathParam("id") Long id
    ) {
        Optional<ReminderModel> reminderOpt = reminderUseCases.getReminderById( id );

        if ( reminderOpt.isEmpty() ) {
            return Response.status( Response.Status.NOT_FOUND ).build();
        }

        ReminderResponse response = ReminderMapper.toResponse( reminderOpt.get() );

        return Response.ok( response ).build();
    }

    /**
     *
     * @param request
     * @return
     */
    @POST
    @Operation(summary = "Create a new reminder")
    @APIResponses({
            @APIResponse(responseCode = "201", description = "Reminder created")
    })
    public Response create( CreateReminderRequest request ) {

        // Map the Request to Model
        ReminderModel reminderModel = ReminderMapper.toDomain( request );

        ReminderModel created = reminderUseCases.createReminder( reminderModel );

        // Remap again
        ReminderResponse response = ReminderMapper.toResponse( created );

        return Response.status( Response.Status.CREATED ).entity( response ).build();
    }

    /**
     *
     * @param id
     * @param request
     * @return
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
            UpdateReminderRequest request
    ) {

        // Map the request to model
        ReminderModel reminderModel = ReminderMapper.toDomain( request );
        reminderModel.setId( id ); // Set the ID into the model

        // Check the model in the db
        Optional<ReminderModel> updated = reminderUseCases.updateReminder( reminderModel );

        if ( updated.isEmpty() )
            return Response.status( Response.Status.NOT_FOUND ).build();

        // Remap again
        ReminderResponse response = ReminderMapper.toResponse( updated.get() );

        return Response.ok( response ).build();
    }

    /**
     *
     * @param id
     * @param request
     * @return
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
            PatchReminderRequest request
    ) {

        // Check the reminder in the db
        Optional<ReminderModel> updated = reminderUseCases.patchReminder( id, request.status() );

        if ( updated.isEmpty() )
            return Response.status( Response.Status.NOT_FOUND ).build();

        // Map the domain to response
        ReminderResponse response = ReminderMapper.toResponse( updated.get() );

        return Response.ok( response ).build();
    }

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
        if ( reminderUseCases.deleteReminder( id ) )
            return Response.noContent().build();
        else
            return Response.status( Response.Status.NOT_FOUND ).build();
    }

}
