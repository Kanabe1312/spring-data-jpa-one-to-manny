package app.products.repository;

import app.products.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findByCategoryNameOrderByPriceDesc(String name);
    long countByCategoryName(String name);
    List<Product> findByCategoryNameAndPriceLessThanOrderByName(
            String name, BigDecimal price
    );
}
