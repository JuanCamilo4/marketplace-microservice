package com.proyectojava.marketplace.app.productos.infraestructure.database.adapter;

import com.proyectojava.marketplace.app.productos.domain.IAdapterCategory;
import com.proyectojava.marketplace.app.productos.domain.model.Category;
import com.proyectojava.marketplace.app.productos.infraestructure.database.mapper.CategoryRepositoryMapper;
import com.proyectojava.marketplace.app.productos.infraestructure.database.repository.postgresql.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class AdapterCategory implements IAdapterCategory {

    @Autowired
    private CategoryRepository repository;

    private final CategoryRepositoryMapper mapper = new CategoryRepositoryMapper();

    @Override
    public Category findById(Long id) {
        return repository.findById(id)
                .map(mapper::mapCategoryEntityToCategoryDomain)
                .orElse(null);
    }
}
