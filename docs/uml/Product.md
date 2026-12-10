
# Product Hierarchy UML Class Diagram

```mermaid
classDiagram

    class Product {
        <<abstract>>
        -Long id
        -String name
        -double price
        +Product()
        +Product(Long id, String name, double price)
        +getId() Long
        +getName() String
        +getPrice() double
        +setId(Long id) void
        +setName(String name) void
        +setPrice(double price) void
        +getSummary()* String
    }

    class Discountable {
        <<interface>>
        +applyDiscount(double rate) void
        +getDiscountedPrice() double
    }



    class DigitalProduct {
        -String downloadURL
        -double fileSizeMB
        -double discountedPrice
        +DigitalProduct()
        +getDownloadURL() String
        +getFileSizeMB() double
        +getSummary() String
        +applyDiscount(double rate) void
        +getDiscountedPrice() double
    }

    class PhysicalProduct {
        -double weightKg
        -String dimensions
        -double discountedPrice
        +PhysicalProduct()
        +getWeightKg() double
        +getDimensions() String
        +getSummary() String
        +applyDiscount(double rate) void
        +getDiscountedPrice() double
    }

    Product <|-- DigitalProduct
    Product <|-- PhysicalProduct

    Discountable <|.. DigitalProduct
    Discountable <|.. PhysicalProduct
```
