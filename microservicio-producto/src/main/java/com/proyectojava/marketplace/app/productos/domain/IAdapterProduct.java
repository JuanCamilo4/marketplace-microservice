package com.proyectojava.marketplace.app.productos.domain;

import com.proyectojava.marketplace.app.productos.domain.model.Product;

public interface IAdapterProduct {

    Product save(Product product);

    Product findById(String id);
}
