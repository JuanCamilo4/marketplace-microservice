package com.proyectojava.marketplace.app.usuarios.application.impl;

import com.proyectojava.marketplace.app.usuarios.application.Helpers.ProfileHelper;
import com.proyectojava.marketplace.app.usuarios.application.IProfileInteractor;
import com.proyectojava.marketplace.app.usuarios.domain.IAdapterProfile;
import com.proyectojava.marketplace.app.usuarios.domain.model.Profile;
import com.proyectojava.marketplace.infraestructure.advice.Advice;
import com.proyectojava.marketplace.infraestructure.advice.AdvicesArchitecture;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProfileInteractor implements IProfileInteractor {

    @Autowired
    private IAdapterProfile adapter;

    @Autowired
    private Advice advice;

    @Override
    public Profile createProfile(Profile profile) {
        Profile profileDb = findProfile(profile.getDocument());
        if (profileDb != null) {
            advice.addAdvice(AdvicesArchitecture.PROFILE_REGISTERED.getCode());
            return null;
        }
        return adapter.saveProfile(profile);
    }

    @Override
    public Profile findProfile(String id) {
        Profile profileDb = adapter.findProfile(id);
        if (profileDb == null) {
            advice.addAdvice(AdvicesArchitecture.PROFILE_NOT_FOUND.getCode());
            return null;
        }
        return profileDb;
    }

    @Override
    public Profile editProfile(String id, Profile profile) {
        Profile profileDb = findProfile(id);
        if (profileDb == null) return null;

        profileDb = ProfileHelper.validateParametersToModify(profileDb, profile);
        log.info("Profile to edit: {}", profileDb);
        Profile profileSaved = adapter.editProfile(profileDb);
        log.info("Profile saved: {}", profileSaved);
        if (profileSaved == null) {
            advice.addAdvice(AdvicesArchitecture.PROFILE_EDIT_ERROR.getCode());
            return null;
        }
        return profileSaved;
    }
}
