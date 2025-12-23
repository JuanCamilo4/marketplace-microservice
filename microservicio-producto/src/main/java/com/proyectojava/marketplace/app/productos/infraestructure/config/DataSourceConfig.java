package com.proyectojava.marketplace.app.productos.infraestructure.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.proyectojava.marketplace.app.productos.infraestructure.database.repository.postgresql")
@EnableMongoRepositories(basePackages = "com.proyectojava.marketplace.app.productos.infraestructure.database.repository.mongo")
@EntityScan(basePackages = "com.proyectojava.marketplace.app.productos.infraestructure.database.entity")
public class DataSourceConfig {
}