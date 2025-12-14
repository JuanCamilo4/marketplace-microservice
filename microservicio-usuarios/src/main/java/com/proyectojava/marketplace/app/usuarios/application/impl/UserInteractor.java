package com.proyectojava.marketplace.app.usuarios.application.impl;

import com.proyectojava.marketplace.app.usuarios.application.IUserInteractor;
import com.proyectojava.marketplace.app.usuarios.domain.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserInteractor implements IUserInteractor {

    @Override
    public boolean signIn(User user) {
        return false;
    }

    @Override
    public User logIn(User user) {
        return null;
    }
}
