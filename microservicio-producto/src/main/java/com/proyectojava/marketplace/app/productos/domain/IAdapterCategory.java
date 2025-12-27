package com.proyectojava.marketplace.app.productos.domain;

import com.proyectojava.marketplace.app.productos.domain.model.Category;

public interface IAdapterCategory {

    Category findById(Long id);

    Category findByIdWithSuBCategories(Long id);

    Category findByTitle(String title);

    Category save(Category category, Category parent);

    boolean validateByTitle(String title);

    Category findByNameWithSubCategories(String name);

}
