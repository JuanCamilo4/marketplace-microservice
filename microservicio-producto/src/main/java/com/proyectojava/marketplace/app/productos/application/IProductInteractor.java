package com.proyectojava.marketplace.app.productos.application;

import com.proyectojava.marketplace.app.productos.domain.model.Product;
import com.proyectojava.marketplace.app.productos.domain.model.ProductProfile;

public interface IProductInteractor {

    Product createProduct(Product product);

    ProductProfile findProduct(String id);
}
