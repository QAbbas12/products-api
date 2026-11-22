package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 3L; // Starts at 3 because we use 1 and 2 below

    public InMemoryProductRepository() {
        // Seed data moved from ProductService
        store.put(1L, new DigitalProduct(1L, "Clean Code (E-book)", 29.99, "/downloads/clean-code.pdf", 4.2));
        store.put(2L, new PhysicalProduct(2L, "27-inch Monitor", 249.99, 5.4, "61cm x 41cm x 18cm"));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Product save(Product product) {
        // If the product has no id, give it the next one
        if (product.getId() == null) {
            product.setId(nextId++);
        }
        // Put it in the map under its id
        store.put(product.getId(), product);
        // Return the product
        return product;
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}