package com.proyectojava.marketplace.infraestructure.advice;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)
@Getter
@Setter
public class Advice {

    List<String> advice;

    public Advice() {
        this.advice = new ArrayList<>();
    }

    public void addAdvice(String advice) {
        if (this.advice == null) this.advice = new ArrayList<>();
        this.advice.add(advice);
    }
}
