package app.view;

import app.products.model.Category;
import app.products.model.Product;
import app.products.repository.CategoryRepository;
import app.products.repository.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
public class ViewProduct {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public ViewProduct(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    public void start() {
        populate();
        list();
    }


    private void populate(){
        productRepository.deleteAll();
        categoryRepository.deleteAll();

        List<Category>categories = categoryRepository.saveAll(List.of(
                new Category("Coffee"),
                new Category("Tea"),
                new Category("Pastry"),
                new Category("Equipment"),
                new Category("Seasonal")
        ));

        productRepository.saveAll(List.of(
                new Product("Espresso", "COF-0001", new BigDecimal("9.50"), 120, categories.get(0)),
                new Product("Cappuccino", "COF-0002", new BigDecimal("13.00"), 80,  categories.get(0)),
                new Product("Flat White", "COF-0003", new BigDecimal("14.50"), 0, categories.get(0)),
                new Product("Green Tea", "TEA-0001", new BigDecimal("11.00"), 40,  categories.get(1)),
                new Product("Black Tea", "TEA-0002", new BigDecimal("10.00"), 4,  categories.get(1)),
                new Product("Croissant", "PAS-0001", new BigDecimal("8.00"), 25,  categories.get(2)),
                new Product("Cheesecake", "PAS-0002", new BigDecimal("18.50"), 3,  categories.get(2)),
                new Product("Brownie", "PAS-0003", new BigDecimal("12.00"), 0,  categories.get(2)),
                new Product("French Press", "EQP-0001", new BigDecimal("129.99"), 7,  categories.get(3)),
                new Product("Coffee Grinder", "EQP-0002", new BigDecimal("249.00"), 2, categories.get(3) )));


        System.out.println("Categorii: " + categoryRepository.count());
        System.out.println("Produse: " + productRepository.count());
    }

    private void list(){
        productRepository.findAll(Sort.by("name")).forEach(product -> System.out.println(
                product.getName() +"---" + product.getCategory().getName()
        ));
    }


    //EX2
    private void methodeDerivate(){
        List<Product> coffeProducts = productRepository.findByCategoryNameOrderByPriceDesc("Coffee");

        long countPastry = productRepository.countByCategoryName("Pastry");

        List<Product> pastryProducts = productRepository.findByCategoryNameAndPriceLessThanOrderByName(
                "Pastry",new BigDecimal("115.00")
        );
        System.out.println("Coffe: " + coffeProducts.stream().map(Product::getName).toList());

        System.out.println("Number of Pastry products: " + countPastry);

        System.out.println("Pastry under 115:" + pastryProducts.stream()
                .map(Product::getName).toList());

    }

}
