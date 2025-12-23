package com.proyectojava.marketplace.app.productos.infraestructure.rest;

import com.proyectojava.marketplace.app.productos.application.IProductInteractor;
import com.proyectojava.marketplace.app.productos.domain.model.Product;
import com.proyectojava.marketplace.app.productos.domain.model.ProductProfile;
import com.proyectojava.marketplace.app.productos.infraestructure.rest.dto.RProduct;
import com.proyectojava.marketplace.app.productos.infraestructure.rest.dto.RProductProfile;
import com.proyectojava.marketplace.app.productos.infraestructure.rest.mapper.ProductControllerMapper;
import com.proyectojava.marketplace.infraestructure.advice.Advice;
import com.proyectojava.marketplace.infraestructure.response.ResponseRest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.proyectojava.marketplace.infraestructure.response.Helpers.buildResponse;

@RestController("/")
@Slf4j
public class ProductController {

    @Autowired
    private IProductInteractor interactor;

    @Autowired
    private Advice advice;

    private final ProductControllerMapper mapper = new ProductControllerMapper();

    @PostMapping("/create-product")
    public ResponseEntity<ResponseRest<RProduct>> save(@RequestBody RProduct rproduct) {
        Product product = mapper.mapRProducToProduct(rproduct);
        log.info("[save] Map product rest to product: {}", product);
        Product interact = interactor.createProduct(product);
        log.info("[save] Interact response: {}", interact);

        if (!advice.getAdvice().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(buildResponse(advice.getAdvice()));
        }
        RProduct response = mapper.mapProductDomainToProductId(interact);
        return ResponseEntity.ok(buildResponse(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseRest<RProductProfile>> find(@PathVariable String id) {
        log.info("[find] Start method find with id: {}", id);
        ProductProfile interact = interactor.findProduct(id);
        log.info("[find] Interact response: {}", interact);

        if (!advice.getAdvice().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(buildResponse(advice.getAdvice()));
        }

        RProductProfile response = mapper.mapProductDomainToProductProfile(interact);
        log.info("[find] Response find product: {}", response);
        return ResponseEntity.ok(buildResponse(response));
    }

}
