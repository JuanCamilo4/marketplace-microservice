package com.proyectojava.marketplace.app.usuarios.infraestructure.database.mapper;

import com.proyectojava.marketplace.app.usuarios.domain.model.Profile;
import com.proyectojava.marketplace.app.usuarios.infraestructure.database.entity.ProfileEntity;
import org.springframework.stereotype.Component;

@Component
public class AdapterProfileMapper {

    public ProfileEntity mapProfileToProfileEntity(Profile profile) {
        ProfileEntity out = new ProfileEntity();
        out.setId(profile.getId());
        out.setUser(profile.getUser());
        out.setDisplayName(profile.getDisplayName());
        out.setName(profile.getName());
        out.setLastName(profile.getLastName());
        out.setPhoto(profile.getPhoto());
        out.setPhone(profile.getPhone());
        out.setDocument(profile.getDocument());
        out.setBirthdate(profile.getBirthdate());
        return out;
    }

    public Profile mapProfileEntityToProfile(ProfileEntity profile) {
        Profile out = new Profile();
        out.setId(profile.getId());
        out.setUser(profile.getUser());
        out.setDisplayName(profile.getDisplayName());
        out.setName(profile.getName());
        out.setLastName(profile.getLastName());
        out.setPhoto(profile.getPhoto());
        out.setPhone(profile.getPhone());
        out.setDocument(profile.getDocument());
        out.setBirthdate(profile.getBirthdate());
        out.setCreatedAt(profile.getCreatedAt().toString());
        out.setLastDate(profile.getAuditDate().toString());
        return out;
    }

}
