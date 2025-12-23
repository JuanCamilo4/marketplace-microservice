package com.proyectojava.marketplace.app.productos.infraestructure.database.mapper;

import com.proyectojava.marketplace.app.productos.domain.model.Category;
import com.proyectojava.marketplace.app.productos.infraestructure.database.entity.CategoryEntity;

public class CategoryRepositoryMapper {

    public Category mapCategoryEntityToCategoryDomain(CategoryEntity categoryEntity) {
        if (categoryEntity == null) {
            return null;
        }
        
        Category out = new Category();
        out.setId(categoryEntity.getId());
        out.setTitle(categoryEntity.getTitle());
        out.setDescription(categoryEntity.getDescription());
        out.setPhoto(categoryEntity.getPhoto());
        out.setParent(categoryEntity.getParent() != null ? categoryEntity.getParent().getId() : null);
        out.setCreatedAt(categoryEntity.getCreatedAt());
        out.setUpdatedAt(categoryEntity.getAuditDate());
        out.setCreatedBy(categoryEntity.getCreatedBy());
        
        return out;
    }

    public CategoryEntity mapCategoryDomainToCategoryEntity(Category category) {
        if (category == null) {
            return null;
        }
        
        CategoryEntity out = new CategoryEntity();
        out.setId(category.getId());
        out.setTitle(category.getTitle());
        out.setDescription(category.getDescription());
        out.setPhoto(category.getPhoto());
        out.setCreatedBy(category.getCreatedBy());
        
        return out;
    }

}
