package com.proyectojava.marketplace.app.usuarios.application.Helpers;

import com.proyectojava.marketplace.app.usuarios.domain.model.Profile;

public class ProfileHelper {

    public static Profile validateParametersToModify(Profile profileOld, Profile profileNew) {
        Profile out = profileOld;
        out.setDisplayName(profileNew.getDisplayName());
        out.setName(profileNew.getName());
        out.setLastName(profileNew.getLastName());
        out.setPhone(profileNew.getPhone());
        return out;
    }

}
