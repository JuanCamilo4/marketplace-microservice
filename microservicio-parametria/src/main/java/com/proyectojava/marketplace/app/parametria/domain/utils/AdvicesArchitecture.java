package com.proyectojava.marketplace.app.parametria.domain.utils;

public enum AdvicesArchitecture {

    ERROR("001", "No se pudo registrar el perfil"),
    PROFILE_REGISTERED("002", "Ya existe un perfil con este documento"),
    PROFILE_NOT_FOUND("003", "El perfíl no existe");

    private final String code;
    private final String message;

    AdvicesArchitecture(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public static String getMessageByCode(String code) {
        for (AdvicesArchitecture e : AdvicesArchitecture.values()) {
            if (e.getCode().equals(code)) return e.getMessage();
        }
        return "";
    }
}
