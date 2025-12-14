package com.proyectojava.marketplace.app.usuarios.application;

import com.proyectojava.marketplace.app.usuarios.domain.model.User;

public interface IUserInteractor {

    boolean signIn(User user);

    User logIn(User user);

}
