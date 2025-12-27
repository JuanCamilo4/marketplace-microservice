package com.proyectojava.marketplace.app.productos.infraestructure.rest;

import com.proyectojava.marketplace.app.productos.application.ICategoryInteractor;
import com.proyectojava.marketplace.app.productos.domain.model.Category;
import com.proyectojava.marketplace.app.productos.infraestructure.rest.dto.RCategory;
import com.proyectojava.marketplace.app.productos.infraestructure.rest.mapper.CategoryControllerMapper;
import com.proyectojava.marketplace.infraestructure.advice.Advice;
import com.proyectojava.marketplace.infraestructure.response.ResponseRest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.proyectojava.marketplace.infraestructure.response.Helpers.buildResponse;

@RestController
@RequestMapping("/category")
@Slf4j
public class CategoryController {

    @Autowired
    private ICategoryInteractor interactor;

    @Autowired
    private Advice advice;

    private final CategoryControllerMapper mapper = new CategoryControllerMapper();

    @GetMapping("/find-id/{id}")
    public ResponseEntity<ResponseRest<RCategory>> findById(@PathVariable Long id, @RequestParam Boolean subCategories) {
        log.info("[findById] Start method find with id: {}", id);
        Category interact = interactor.findById(id, subCategories != null && subCategories);
        log.info("[findById] Interact response: {}", interact);

        if (!advice.getAdvice().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(buildResponse(advice.getAdvice()));
        }

        RCategory response = mapper.mapCategoryDomainToRCategory(interact);
        log.info("[findById] Response find category: {}", response);
        return ResponseEntity.ok(buildResponse(response));
    }

    @GetMapping("/find-name/{name}")
    public ResponseEntity<ResponseRest<RCategory>> findByName(@PathVariable String name, @RequestParam Boolean subCategories) {
        log.info("[findByName] Start method find with id: {}", name);
        Category interact = interactor.findByName(name, subCategories != null && subCategories);
        log.info("[findByName] Interact response: {}", interact);

        if (!advice.getAdvice().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(buildResponse(advice.getAdvice()));
        }

        RCategory response = mapper.mapCategoryDomainToRCategory(interact);
        log.info("[findByName] Response find category: {}", response);
        return ResponseEntity.ok(buildResponse(response));
    }

    @PostMapping("/create-category")
    public ResponseEntity<ResponseRest<String>> createCategory(@RequestBody RCategory category) {
        log.info("[createCategory] Start method create category with id: {}", category.getId());
        Category categoryDomain = mapper.mapRCategoryToCategoryDomain(category);
        Category interact = interactor.createCategory(categoryDomain);
        log.info("[createCategory] Interact response: {}", interact);

        if (!advice.getAdvice().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(buildResponse(advice.getAdvice()));
        }
        String response = String.valueOf(interact.getId());
        log.info("[createCategory] Response create category id: {}", response);
        return ResponseEntity.ok(buildResponse(response));
    }

}
