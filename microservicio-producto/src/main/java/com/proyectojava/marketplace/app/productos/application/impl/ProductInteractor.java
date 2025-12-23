package com.proyectojava.marketplace.app.productos.application.impl;

import com.proyectojava.marketplace.app.productos.application.client.UserClient;
import com.proyectojava.marketplace.app.productos.application.client.dto.RProfile;
import com.proyectojava.marketplace.app.productos.application.helpers.ProductHelper;
import com.proyectojava.marketplace.app.productos.application.IProductInteractor;
import com.proyectojava.marketplace.app.productos.application.useCase.CategoryUseCase;
import com.proyectojava.marketplace.app.productos.domain.IAdapterProduct;
import com.proyectojava.marketplace.app.productos.domain.model.Category;
import com.proyectojava.marketplace.app.productos.domain.model.Product;
import com.proyectojava.marketplace.app.productos.domain.model.ProductProfile;
import com.proyectojava.marketplace.app.productos.domain.model.Profile;
import com.proyectojava.marketplace.infraestructure.advice.Advice;
import com.proyectojava.marketplace.infraestructure.advice.AdvicesArchitecture;
import com.proyectojava.marketplace.infraestructure.response.ResponseRest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ProductInteractor implements IProductInteractor {

    @Autowired
    private Advice advice;

    @Autowired
    private IAdapterProduct adapter;

    @Autowired
    private UserClient userClient;

    @Autowired
    private CategoryUseCase useCaseCategory;

    ProductHelper helper = new ProductHelper();

    @Override
    public Product createProduct(Product product) {
        boolean validateData = helper.validateDataCreate(product);
        if (!validateData) {
            advice.addAdvice(AdvicesArchitecture.PARAMETERS_NOT_FOUND.getCode());
            return null;
        }

        try {
            ResponseRest<RProfile> userResponse = userClient.findProfile(product.getCreatedBy());
            log.info("[createProduct] Validate if exist user with id {}: {}", product.getCreatedBy(), userResponse.getData().getDisplayName());
        } catch (Exception e) {
            log.error("[createProduct] Error al validar usuario: {}", e.getMessage());
            advice.addAdvice(AdvicesArchitecture.PROFILE_NOT_FOUND.getCode());
            return null;
        }

        boolean existCategory = useCaseCategory.validateExistCategory(Long.valueOf(product.getCategory()));
        log.info("[createProduct] Validate if exist category with id {}: {}", product.getCategory(), existCategory);

        if (!existCategory) {
            advice.addAdvice(AdvicesArchitecture.CATEGORY_NOT_FOUND.getCode());
            return null;
        }

        return adapter.save(product);
    }

    @Override
    public ProductProfile findProduct(String id) {
        Product product = adapter.findById(id);

        if (product == null) {
            advice.addAdvice(AdvicesArchitecture.PRODUCT_NOT_FOUND.getCode());
            return null;
        }

        ResponseRest<RProfile> user = userClient.findProfile(product.getCreatedBy());

        return mapUserIntoProduct(user.getData(), product);
    }

    private ProductProfile mapUserIntoProduct(RProfile data, Product product) {
        ProductProfile out = new ProductProfile();
        out.setId(product.getId());
        out.setCategory(product.getCategory());
        out.setDescription(product.getDescription());
        out.setImages(product.getImages());
        out.setTitle(product.getTitle());

        Profile profile = new Profile();
        profile.setDisplayName(data.getDisplayName());
        profile.setName(data.getName());
        profile.setPhoto(data.getPhoto());
        profile.setLastName(data.getLastName());
        out.setCreatedBy(profile);
        return out;
    }

}
