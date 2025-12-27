package com.proyectojava.marketplace.app.productos.infraestructure.database.adapter;

import com.proyectojava.marketplace.app.productos.domain.IAdapterCategory;
import com.proyectojava.marketplace.app.productos.domain.model.Category;
import com.proyectojava.marketplace.app.productos.infraestructure.database.entity.CategoryEntity;
import com.proyectojava.marketplace.app.productos.infraestructure.database.mapper.CategoryRepositoryMapper;
import com.proyectojava.marketplace.app.productos.infraestructure.database.repository.postgresql.CategoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Slf4j
public class AdapterCategory implements IAdapterCategory {

    @Autowired
    private CategoryRepository repository;

    private final CategoryRepositoryMapper mapper = new CategoryRepositoryMapper();

    @Override
    public Category findById(Long id) {
        return repository.findById(id)
                .map(mapper::mapCategoryEntityToCategoryDomainSimple)
                .orElse(null);
    }

    @Override
    public Category findByIdWithSuBCategories(Long id) {
        return repository.findByIdWithSubCategories(id)
                .map(mapper::mapCategoryEntityToCategoryDomain)
                .orElse(null);
    }

    @Override
    public Category findByTitle(String title) {
        return repository.findByTitle(title)
                .map(mapper::mapCategoryEntityToCategoryDomainSimple)
                .orElse(null);
    }

    @Override
    public Category save(Category category, Category parent) {
        CategoryEntity entity = mapper.mapCategoryDomainToCategoryEntity(category, parent);
        return mapper.mapCategoryEntityToCategoryDomain(repository.save(entity));
    }

    @Override
    public boolean validateByTitle(String title) {
        return repository.existsByTitle(title);
    }

    @Override
    public Category findByNameWithSubCategories(String name) {
        return repository.findByNameWithSubCategories(name)
                .map(mapper::mapCategoryEntityToCategoryDomain)
                .orElse(null);
    }


}
