package com.proyectojava.marketplace.app.productos.infraestructure.database.mapper;

import com.proyectojava.marketplace.app.productos.domain.model.Category;
import com.proyectojava.marketplace.app.productos.infraestructure.database.entity.CategoryEntity;

import java.util.List;
import java.util.stream.Collectors;

public class CategoryRepositoryMapper {

    public Category mapCategoryEntityToCategoryDomain(CategoryEntity categoryEntity) {
        if (categoryEntity == null) {
            return null;
        }
        
        Category out = mapCategoryEntityToCategoryDomainSimple(categoryEntity);

        if (categoryEntity.getSubCategories() != null && !categoryEntity.getSubCategories().isEmpty()) {
            List<Category> subCategories = categoryEntity.getSubCategories().stream()
                    .map(this::mapCategoryEntityToCategoryDomainSimple)
                    .collect(Collectors.toList());
            out.setSubCategories(subCategories);
        }
        
        return out;
    }

    public Category mapCategoryEntityToCategoryDomainSimple(CategoryEntity categoryEntity) {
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

    public CategoryEntity mapCategoryDomainToCategoryEntity(Category category, Category parent) {
        if (category == null) {
            return null;
        }
        
        CategoryEntity out = new CategoryEntity();
        out.setId(category.getId());
        out.setTitle(category.getTitle());
        out.setDescription(category.getDescription());
        out.setPhoto(category.getPhoto());
        out.setCreatedBy(category.getCreatedBy());

        if (parent != null) {
            CategoryEntity parentEntity = new CategoryEntity();
            parentEntity.setId(parent.getId());
            parentEntity.setTitle(parent.getTitle());
            parentEntity.setDescription(parent.getDescription());
            parentEntity.setPhoto(parent.getPhoto());
            out.setParent(parentEntity);
            return out;
        }

        out.setParent(null);
        return out;
    }

}
