package com.proyectojava.marketplace.app.productos.infraestructure.database.adapter;

import com.proyectojava.marketplace.app.productos.domain.IAdapterProduct;
import com.proyectojava.marketplace.app.productos.domain.model.Product;
import com.proyectojava.marketplace.app.productos.infraestructure.database.entity.ProductEntity;
import com.proyectojava.marketplace.app.productos.infraestructure.database.mapper.ProducRepositorytMapper;
import com.proyectojava.marketplace.app.productos.infraestructure.database.repository.mongo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class AdapterProduct implements IAdapterProduct {

    @Autowired
    private ProductRepository repository;

    ProducRepositorytMapper mapper = new ProducRepositorytMapper();

    @Override
    public Product save(Product product) {
        ProductEntity entity = mapper.mapProductDomainToProductEntity(product);
        ProductEntity entityDb = repository.save(entity);
        return mapper.mapProductEntityToProductDomain(entityDb);
    }

    @Override
    public Product findById(String id) {
        return repository.findById(id)
                .map(entity -> mapper.mapProductEntityToProductDomain(entity))
                .orElse(null);
    }
}
