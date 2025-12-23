package com.proyectojava.marketplace.app.productos.infraestructure.database.repository.mongo;

import com.proyectojava.marketplace.app.productos.infraestructure.database.entity.ProductEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<ProductEntity, String> {


}
