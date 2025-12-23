package com.proyectojava.marketplace.app.productos.application.client;

import com.proyectojava.marketplace.app.productos.application.client.dto.RProfile;
import com.proyectojava.marketplace.infraestructure.response.ResponseRest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "microservicio-usuarios")
public interface UserClient {

    @GetMapping("/{id}")
    ResponseRest<RProfile> findProfile(@PathVariable String id);

}
