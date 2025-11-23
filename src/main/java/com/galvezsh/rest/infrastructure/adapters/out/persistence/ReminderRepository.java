package com.galvezsh.rest.infrastructure.adapters.out.persistence;

import com.galvezsh.rest.application.ports.out.ReminderRepositoryPort;
import com.galvezsh.rest.domain.model.ReminderModel;
import com.galvezsh.rest.domain.model.ReminderStatus;
import com.galvezsh.rest.infrastructure.adapters.out.persistence.entity.ReminderEntity;
import com.galvezsh.rest.infrastructure.mappers.ReminderMapper;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ReminderRepository implements ReminderRepositoryPort {

    // Must be the same as persistence.xml -> persistence-unit name="notifierJpa"
    @PersistenceContext( unitName = "notifierJpa")
    private EntityManager entityManager;

//    @Inject (Not needed)
//    public ReminderRepository( EntityManager entityManager ) {
//        this.entityManager = entityManager;
//    }

    @Override
    public List<ReminderModel> getAll() {
        List<ReminderEntity> result =
                entityManager.createQuery( "SELECT r FROM ReminderEntity r", ReminderEntity.class ).getResultList();

        return result.stream().map( ReminderMapper::toDomain ).toList();
    }

    @Override
    public List<ReminderModel> getAllWithParameters( ReminderStatus status ) {
        List<ReminderEntity> result =
                entityManager.createQuery( "SELECT r FROM ReminderEntity r WHERE r.status = :status", ReminderEntity.class )
                        .setParameter( "status", status )
                        .getResultList();

        return result.stream().map( ReminderMapper::toDomain ).toList();
    }

    @Override
    public Optional<ReminderModel> getOne( Long id ) {
        ReminderEntity entity = entityManager.find( ReminderEntity.class, id );

        return Optional.ofNullable( entity ).map( ReminderMapper::toDomain );
    }

    @Override
    @Transactional
    public ReminderModel save( ReminderModel model ) {
        ReminderEntity entity = ReminderMapper.toEntity( model );

        // Save the data in the DB
        entityManager.persist( entity );

        // Synchronize with the DB and generate the ID
        entityManager.flush();

        return ReminderMapper.toDomain( entity );
    }

    @Override
    @Transactional
    public Optional<ReminderModel> update( ReminderModel request ) {
        ReminderEntity entityInDb = entityManager.find( ReminderEntity.class, request.getId() );
        if ( entityInDb != null ) {

            ReminderEntity newEntity = ReminderMapper.toEntity( request );

            // Update the new entity with the actual in the DB
            ReminderEntity merged = entityManager.merge( newEntity );

            return Optional.of( ReminderMapper.toDomain( merged ) );
        } else
            return Optional.empty();
    }

    @Override
    @Transactional
    public Optional<ReminderModel> patch( Long id, ReminderStatus status ) {
        ReminderEntity entityInDb = entityManager.find( ReminderEntity.class, id );
        if ( entityInDb != null ) {

            entityInDb.setStatus( status );
            entityInDb.setModifiedAt( LocalDateTime.now() );

            // We merge the same entity in the db with the new modified STATUS
            entityManager.merge( entityInDb );

            return Optional.of( ReminderMapper.toDomain( entityInDb ) );
        } else
            return Optional.empty();
    }

    @Override
    @Transactional
    public boolean delete( Long id ) {
        ReminderEntity entity = entityManager.find( ReminderEntity.class, id );

        if (entity != null) {
            entityManager.remove( entity );
            return true;
        } else
            return false;
    }
}
