package com.proyectojava.marketplace.app.productos.infraestructure.rest.mapper;

import com.proyectojava.marketplace.app.productos.domain.model.Product;
import com.proyectojava.marketplace.app.productos.domain.model.ProductProfile;
import com.proyectojava.marketplace.app.productos.domain.model.Profile;
import com.proyectojava.marketplace.app.productos.infraestructure.database.entity.ProductEntity;
import com.proyectojava.marketplace.app.productos.infraestructure.rest.dto.RProduct;
import com.proyectojava.marketplace.app.productos.infraestructure.rest.dto.RProductProfile;
import com.proyectojava.marketplace.app.productos.infraestructure.rest.dto.RProfile;

public class ProductControllerMapper {

    public RProduct mapProductDomainToProductId(Product product) {
        RProduct out = new RProduct();
        out.setId(product.getId());
        out.setImages(product.getImages());
        return out;
    }

    public Product mapRProducToProduct(RProduct product) {
        Product out = new Product();
        out.setId(product.getId());
        out.setCategory(product.getCategory());
        out.setDescription(product.getDescription());
        out.setImages(product.getImages());
        out.setTitle(product.getTitle());
        out.setCreatedBy(product.getCreatedBy());
        return out;
    }

    public RProductProfile mapProductDomainToProductProfile(ProductProfile product) {
        RProductProfile out = new RProductProfile();
        out.setId(product.getId());
        out.setCategory(product.getCategory());
        out.setDescription(product.getDescription());
        out.setImages(product.getImages());
        out.setTitle(product.getTitle());
        out.setCreatedBy(mapProfileIntoProduct(product.getCreatedBy()));
        return out;
    }

    private RProfile mapProfileIntoProduct(Profile profile) {
        RProfile out = new RProfile();
        out.setName(profile.getName());
        out.setPhoto(profile.getPhoto());
        out.setDisplayName(profile.getDisplayName());
        out.setLastName(profile.getLastName());
        return out;
    }
}
