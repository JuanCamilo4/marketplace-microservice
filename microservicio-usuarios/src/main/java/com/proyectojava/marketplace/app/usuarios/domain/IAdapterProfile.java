package com.proyectojava.marketplace.app.usuarios.domain;

import com.proyectojava.marketplace.app.usuarios.domain.model.Profile;

public interface IAdapterProfile {

    Profile saveProfile(Profile profile);

    Profile findProfile(String id);

    Profile editProfile(Profile profileDb);
}
