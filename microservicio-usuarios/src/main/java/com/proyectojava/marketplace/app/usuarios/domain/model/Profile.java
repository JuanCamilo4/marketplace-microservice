package com.proyectojava.marketplace.app.usuarios.domain.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Profile {

    private String id;
    private String user;
    private String displayName;
    private String name;
    private String lastName;
    private String photo;
    private String phone;
    private String document;
    private String birthdate;
    private String createdAt;
    private String lastDate;

}
