package com.proyectojava.marketplace.app.productos.infraestructure.database.repository;

import com.proyectojava.marketplace.app.productos.infraestructure.database.entity.ProductEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<ProductEntity, String> {


}
