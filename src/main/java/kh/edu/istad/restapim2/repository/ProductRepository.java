
package kh.edu.istad.restapim2.repository;

import kh.edu.istad.restapim2.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("""
            SELECT p
            FROM Product AS p
            WHERE p.isAvailable = ?1 AND p.quantity > ?2
            """)
    List<Product> findAvailableProduct(Boolean isAvailable, Integer quantity);
}