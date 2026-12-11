
package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryProductRepository
        implements ProductRepository {

    private final List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    @Override
    public Product save(Product product) {

        if (product.getId() == null) {
            product.setId(nextId++);
        } else {
            nextId = Math.max(nextId, product.getId() + 1);
        }

        products.removeIf(
                p -> p.getId().equals(product.getId()));

        products.add(product);

        return product;
    }

    @Override
    public void delete(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }
}
