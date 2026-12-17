package kh.edu.istad.restapim2;

import kh.edu.istad.restapim2.model.Category;
import kh.edu.istad.restapim2.repository.CategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;
@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testFilterCategories(){
    String name = "tric";
    Sort sort = Sort.by(Sort.Direction.ASC,"name" );
    List<Category> categories = categoryRepository.filterCategories(name, sort);
    categories.forEach(Category category -> {
        IO.println("Category found: " + category.getId() + " - " + category.getName());
    });
}

}