package com.proyectojava.marketplace.app.usuarios.infraestructure.database.adapters;

import com.proyectojava.marketplace.app.usuarios.domain.IAdapterProfile;
import com.proyectojava.marketplace.app.usuarios.domain.model.Profile;
import com.proyectojava.marketplace.app.usuarios.infraestructure.database.entity.ProfileEntity;
import com.proyectojava.marketplace.app.usuarios.infraestructure.database.mapper.AdapterProfileMapper;
import com.proyectojava.marketplace.app.usuarios.infraestructure.database.repository.ProfileRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Slf4j
@Repository
public class AdapterProfile implements IAdapterProfile {

    @Autowired
    private ProfileRepository repository;

    @Autowired
    private AdapterProfileMapper mapper;

    @Override
    public Profile saveProfile(Profile profile) {
        ProfileEntity profileBefore = mapper.mapProfileToProfileEntity(profile);
        profileBefore.onCreate();
        ProfileEntity profileEntity = repository.save(profileBefore);
        log.info("Profile saved: {}", profileEntity.toString());
        return mapper.mapProfileEntityToProfile(profileEntity);
    }

    @Override
    public Profile findProfile(String id) {
        Optional<ProfileEntity> profileEntity = repository.findByDocumentOrId(id);
        return profileEntity.map(entity -> mapper.mapProfileEntityToProfile(entity)).orElse(null);
    }

    @Override
    public Profile editProfile(Profile profile) {
        ProfileEntity profileBefore = mapper.mapProfileToProfileEntity(profile);
        profileBefore.onUpdate();
        ProfileEntity profileEntity = repository.save(profileBefore);
        log.info("Profile edit: {}", profileEntity.toString());
        return mapper.mapProfileEntityToProfile(profileEntity);
    }
}
