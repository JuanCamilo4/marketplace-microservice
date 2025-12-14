package com.proyectojava.marketplace.app.parametria.domain.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter
@Setter
@ToString
public class Parametry {

    com.proyectojava.marketplace.infraestructure.advice.Advice advice2;

    private Long id;
    private String flow;
    private String subFlow;
    private String value;
    private Date createdAt;
    private Date auditDate;

}
