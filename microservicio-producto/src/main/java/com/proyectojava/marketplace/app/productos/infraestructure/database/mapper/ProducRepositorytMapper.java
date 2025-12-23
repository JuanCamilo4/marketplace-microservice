package com.proyectojava.marketplace.app.productos.infraestructure.database.mapper;

import com.proyectojava.marketplace.app.productos.domain.model.Product;
import com.proyectojava.marketplace.app.productos.infraestructure.database.entity.ProductEntity;

import java.util.ArrayList;

public class ProducRepositorytMapper {

    public ProductEntity mapProductDomainToProductEntity(Product product) {
        ProductEntity out = new ProductEntity();
        out.setId(product.getId());
        out.setCategory(product.getCategory());
        out.setDescription(product.getDescription());
        out.setTitle(product.getTitle());
        out.setCreatedBy(product.getCreatedBy());

        if (product.getImages() != null && !product.getImages().isEmpty()) {
            out.setImages(product.getImages());
        } else {
            out.setImages(new ArrayList<>());
        }

        out.onCreate();
        out.onUpdate();
        return out;
    }

    public Product mapProductEntityToProductDomain(ProductEntity product) {
        Product out = new Product();
        out.setId(product.getId());
        out.setCategory(product.getCategory());
        out.setDescription(product.getDescription());
        out.setImages(product.getImages());
        out.setTitle(product.getTitle());
        out.setCreatedBy(product.getCreatedBy());
        return out;
    }

}
