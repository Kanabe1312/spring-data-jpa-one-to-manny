package app.view;

import app.products.repository.CategoryRepository;
import app.products.repository.ProductRepository;
import org.springframework.stereotype.Component;

@Component
public class ViewProduct {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public ViewProduct(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    public void start() {
    }
}
