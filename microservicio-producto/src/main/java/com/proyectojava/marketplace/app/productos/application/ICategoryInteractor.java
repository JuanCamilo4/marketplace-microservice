package com.proyectojava.marketplace.app.productos.application;

import com.proyectojava.marketplace.app.productos.domain.model.Category;

public interface ICategoryInteractor {

    Category createCategory(Category category);

    Category findById(Long id, boolean subcategories);

    Category editCategory(Long id, Category category);

    Category findByName(String name, boolean subcategories);

}
