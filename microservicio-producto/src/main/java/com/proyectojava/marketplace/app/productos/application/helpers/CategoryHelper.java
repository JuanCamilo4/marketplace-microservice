package com.proyectojava.marketplace.app.productos.application.helpers;

import com.proyectojava.marketplace.app.productos.domain.model.Category;

public class CategoryHelper {

    public boolean validateInputData(Category category) {
        return category != null && category.getTitle() != null && !category.getTitle().isEmpty() && category.getPhoto() != null && !category.getPhoto().isEmpty();
    }

}
