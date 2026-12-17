package kh.edu.istad.restapim2.repository;


import jakarta.transaction.Transactional;
import kh.edu.istad.restapim2.model.Category;
import org.springdoc.core.converters.models.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.beans.Transient;
import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    @Transactional
    @Modifying
    @Query("UPDATE Category c SET c.icon = :icon WHERE c.id = : id")
    void updateCategoryIcon(Integer id, String icon);
    @Query("SELECT c FROM Category c WHERE lower(c.name) LIKE %?#{[0]}%")
    List<Category> filterCategories(String name, Sort sort);
}