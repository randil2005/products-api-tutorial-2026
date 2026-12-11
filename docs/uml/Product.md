
# Product Hierarchy UML Class Diagram

```mermaid
classDiagram


    class ProductController {
        -ProductService productService
    }
    class ProductService {
        -ProductRepository repository
        +getAllProducts() List~Product~
        +findById(Long id) Product
        +addProduct(Product product) Product
        +deleteProduct(Long id) void
    }

    class ProductRepository {
        <<interface>>
        +findAll() List~Product~
        +findById(Long id) Optional~Product~
        +save(Product product) Product
        +delete(Long id) void
    }

    class InMemoryProductRepository {
        -Map~Long, Product~ store
        -Long nextId
        +findAll() List~Product~
        +findById(Long id) Optional~Product~
        +save(Product product) Product
        +delete(Long id) void
    }



    ProductRepository <|.. InMemoryProductRepository
    ProductController ..> ProductService
    ProductService ..> ProductRepository



    