package com.proyectojava.marketplace.app.usuarios.infraestructure.database.repository;

import com.proyectojava.marketplace.app.usuarios.infraestructure.database.entity.ProfileEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.Optional;

public interface ProfileRepository extends MongoRepository<ProfileEntity, String> {

    @Query(value = "{ '$or': [ { 'document': ?0 }, { '_id': ?0 } ] }")
    Optional<ProfileEntity> findByDocumentOrId(String id);

}
