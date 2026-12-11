I applied the Dependency Inversion Principle in ProductService.java by depending on the ProductRepository interface instead of a concrete storage implementation, improving modularity.

Constructor injection allows me to test ProductService using a mock ProductRepository without starting the Spring application or relying on actual product storage.

If I replace InMemoryProductRepository with a database-backed implementation of ProductRepository, only the storage implementation and its configuration need to change, while ProductService and ProductController can remain unchanged.