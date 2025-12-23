package com.proyectojava.marketplace.app.productos.application.helpers;

import com.proyectojava.marketplace.app.productos.domain.model.Product;

public class ProductHelper {

    public boolean validateDataCreate(Product product) {
        return product.getTitle() != null && product.getDescription() != null && !product.getImages().isEmpty() && product.getCategory() != null && !product.getCategory().isEmpty();
    }

}
