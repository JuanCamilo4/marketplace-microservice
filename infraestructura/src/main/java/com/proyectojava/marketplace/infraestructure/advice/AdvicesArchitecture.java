package com.proyectojava.marketplace.infraestructure.advice;

import lombok.Getter;

@Getter
public enum AdvicesArchitecture {

    PARAMETERS_NOT_FOUND("000", "Faltan parametros de entrada o salida"),
    ERROR("001", "No se pudo registrar el perfil"),
    PROFILE_REGISTERED("002", "Ya existe un perfil con este documento"),
    USER_REGISTERED("003", "Ya existe un ususario con ese correo"),
    PROFILE_NOT_FOUND("004", "El perfíl no existe"),
    PROFILE_WITHOUT_USER("005", "No existe usuario asociado a este perfil"),
    PROFILE_EDIT_ERROR("006", "No se puedo modificar el perfíl");

    private final String code;
    private final String message;

    AdvicesArchitecture(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public static String getMessageByCode(String code) {
        for (AdvicesArchitecture e : AdvicesArchitecture.values()) {
            if (e.getCode().equals(code)) return e.getMessage();
        }
        return "";
    }


}
