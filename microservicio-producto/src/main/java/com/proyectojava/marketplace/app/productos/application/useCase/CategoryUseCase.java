package com.proyectojava.marketplace.app.productos.application.useCase;

import com.proyectojava.marketplace.app.productos.domain.IAdapterCategory;
import com.proyectojava.marketplace.app.productos.domain.IAdapterProduct;
import com.proyectojava.marketplace.app.productos.domain.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CategoryUseCase {

    @Autowired
    private IAdapterProduct repositoryProduct;

    @Autowired
    private IAdapterCategory repositoryCategory;

    /**
     * Valida si una categoria existe en la base de datos
     * @param id Id de la categoría
     * @return true si la categoría existe, false en caso contrario
     */
    public boolean validateExistCategory(Long id) {
        return repositoryCategory.findById(id) != null;
    }

}
