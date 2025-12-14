package com.proyectojava.marketplace.app.usuarios.application;

import com.proyectojava.marketplace.app.usuarios.domain.model.Profile;
import com.proyectojava.marketplace.app.usuarios.infraestructure.rest.dto.RProfile;

public interface IProfileInteractor {

    Profile createProfile(Profile profile);

    Profile findProfile(String id);

    Profile editProfile(String id, Profile profile);
}
