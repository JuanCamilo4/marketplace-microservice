package com.proyectojava.marketplace.app.productos.application.impl;

import com.proyectojava.marketplace.app.productos.application.ICategoryInteractor;
import com.proyectojava.marketplace.app.productos.application.helpers.CategoryHelper;
import com.proyectojava.marketplace.app.productos.domain.IAdapterCategory;
import com.proyectojava.marketplace.app.productos.domain.model.Category;
import com.proyectojava.marketplace.infraestructure.advice.Advice;
import com.proyectojava.marketplace.infraestructure.advice.AdvicesArchitecture;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CategoryInteractor implements ICategoryInteractor {

    @Autowired
    private IAdapterCategory adapter;

    @Autowired
    private Advice advice;

    private final CategoryHelper helper = new CategoryHelper();

    @Override
    public Category createCategory(Category category) {
        boolean validateData = helper.validateInputData(category);
        if (!validateData) {
            advice.addAdvice(AdvicesArchitecture.PARAMETERS_NOT_FOUND.getCode());
            return null;
        }

        boolean categoryTitle = adapter.validateByTitle(category.getTitle());
        if (categoryTitle) {
            advice.addAdvice(AdvicesArchitecture.CATEGORY_REGISTERED.getCode());
            return null;
        }

        Category parentCategory = null;
        if (category.getParent() != null) {
            parentCategory = adapter.findById(category.getParent());
            if (parentCategory == null) {
                advice.addAdvice(AdvicesArchitecture.CATEGORY_PARENT_NOT_FOUND.getCode());
                return null;
            }
        }

        return adapter.save(category, parentCategory);
    }

    @Override
    public Category findById(Long id, boolean subcategories) {
        Category category = null;
        log.info("[findById] Start finding category for id: {} with subcategories: {}", id, subcategories);
        if (subcategories) {
            log.info("[findById] Finding category with subcategories for id: {}", id);
            category = adapter.findByIdWithSuBCategories(id);
        } else {
            log.info("[findById] Finding category without subcategories for id: {}", id);
            category = adapter.findById(id);
        }
        log.info("[findById] Category found: {}", category);

        if (category == null) {
            advice.addAdvice(AdvicesArchitecture.CATEGORY_NOT_FOUND.getCode());
            return null;
        }

        return category;
    }

    @Override
    public Category editCategory(Long id, Category category) {
        return null;
    }

    @Override
    public Category findByName(String name, boolean subcategories) {
        Category category = null;
        if (subcategories) {
            category = adapter.findByNameWithSubCategories(name);
        } else {
            category = adapter.findByTitle(name);
        }

        if (category == null) {
            advice.addAdvice(AdvicesArchitecture.CATEGORY_NOT_FOUND.getCode());
            return null;
        }

        return category;
    }


}
