package com.proyectojava.marketplace.app.productos.infraestructure.rest.mapper;

import com.proyectojava.marketplace.app.productos.domain.model.Category;
import com.proyectojava.marketplace.app.productos.infraestructure.rest.dto.RCategory;

import java.util.List;
import java.util.stream.Collectors;

public class CategoryControllerMapper {

    public RCategory mapCategoryDomainToRCategory(Category category) {
        if (category == null) {
            return null;
        }

        RCategory rCategory = mapCategoryDomainToRCategorySimple(category);

        if (category.getSubCategories() != null && !category.getSubCategories().isEmpty()) {
            List<RCategory> subCategories = category.getSubCategories().stream()
                    .map(this::mapCategoryDomainToRCategorySimple)
                    .collect(Collectors.toList());
            rCategory.setSubCategories(subCategories);
        }

        return rCategory;
    }

    private RCategory mapCategoryDomainToRCategorySimple(Category category) {
        if (category == null) {
            return null;
        }

        RCategory rCategory = new RCategory();
        rCategory.setId(category.getId());
        rCategory.setTitle(category.getTitle());
        rCategory.setDescription(category.getDescription());
        rCategory.setPhoto(category.getPhoto());
        rCategory.setParent(category.getParent());
        rCategory.setCreatedAt(category.getCreatedAt());
        rCategory.setUpdatedAt(category.getUpdatedAt());
        rCategory.setCreatedBy(category.getCreatedBy());
        return rCategory;
    }

    public Category mapRCategoryToCategoryDomain(RCategory rCategory) {
        if (rCategory == null) {
            return null;
        }

        Category category = new Category();
        category.setId(rCategory.getId());
        category.setTitle(rCategory.getTitle());
        category.setDescription(rCategory.getDescription());
        category.setPhoto(rCategory.getPhoto());
        category.setParent(rCategory.getParent());
        category.setCreatedAt(rCategory.getCreatedAt());
        category.setUpdatedAt(rCategory.getUpdatedAt());
        category.setCreatedBy(rCategory.getCreatedBy());

        return category;
    }
}
