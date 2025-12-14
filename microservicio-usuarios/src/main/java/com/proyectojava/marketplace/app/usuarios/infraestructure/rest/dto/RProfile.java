package com.proyectojava.marketplace.app.usuarios.infraestructure.rest.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class RProfile {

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
