package com.proyectojava.marketplace.app.productos.infraestructure.database.repository.postgresql;

import com.mongodb.lang.NonNullApi;
import com.proyectojava.marketplace.app.productos.infraestructure.database.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {

    // Buscar categorías principales (sin padre)
    List<CategoryEntity> findByParentIsNull();

    // Buscar subcategorías de una categoría específica
    List<CategoryEntity> findByParentId(Long parentId);

    // Buscar categoría por título
    @Query("SELECT c FROM CategoryEntity c WHERE c.title = :title")
    Optional<CategoryEntity> findByTitle(String title);

    // Buscar categoría con su padre cargado (evita lazy loading)
    @Query("SELECT c FROM CategoryEntity c LEFT JOIN FETCH c.parent WHERE c.id = :id")
    Optional<CategoryEntity> findByIdWithParent(@Param("id") Long id);

    // Buscar categoría con todas sus subcategorías cargadas
    @Query("SELECT c FROM CategoryEntity c LEFT JOIN FETCH c.subCategories WHERE c.id = :id")
    Optional<CategoryEntity> findByIdWithSubCategories(@Param("id") Long id);

    // Buscar categoría con todas sus subcategorías cargadas
    @Query("SELECT c FROM CategoryEntity c LEFT JOIN FETCH c.title WHERE c.title = :title")
    Optional<CategoryEntity> findByNameWithSubCategories(@Param("title") String title);

    // Buscar todas las categorías principales con sus subcategorías
    @Query("SELECT DISTINCT c FROM CategoryEntity c LEFT JOIN FETCH c.subCategories WHERE c.parent IS NULL")
    List<CategoryEntity> findAllRootCategoriesWithSubCategories();

    // Buscar categorías creadas por un usuario específico
    List<CategoryEntity> findByCreatedBy(String createdBy);

    // Verificar si existe una categoría con el título dado
    boolean existsByTitle(String title);
}
