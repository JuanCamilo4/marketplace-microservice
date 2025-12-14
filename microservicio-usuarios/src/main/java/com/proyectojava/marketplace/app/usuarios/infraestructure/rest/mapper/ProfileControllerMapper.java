package com.proyectojava.marketplace.app.usuarios.infraestructure.rest.mapper;

import com.proyectojava.marketplace.app.usuarios.domain.model.Profile;
import com.proyectojava.marketplace.app.usuarios.infraestructure.rest.dto.RProfile;
import org.springframework.stereotype.Component;

@Component
public class ProfileControllerMapper {

    public static Profile mapProfileControllerToProfileDomain(RProfile profile) {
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
        return out;
    }

    public static String mapProfileDomainToProfileId(Profile profile) {
        if (profile == null) return null;
        return profile.getId();
    }

    public static RProfile mapProfileDomainToProfileController(Profile profile) {
        RProfile out = new RProfile();
        out.setId(profile.getId());
        out.setUser(profile.getUser());
        out.setDisplayName(profile.getDisplayName());
        out.setName(profile.getName());
        out.setLastName(profile.getLastName());
        out.setPhoto(profile.getPhoto());
        out.setPhone(profile.getPhone());
        out.setDocument(profile.getDocument());
        out.setBirthdate(profile.getBirthdate());
        out.setCreatedAt(profile.getCreatedAt());
        out.setLastDate(profile.getLastDate());
        return out;
    }

}
