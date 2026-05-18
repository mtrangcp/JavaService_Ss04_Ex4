package com.btvn.ss4ex4;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    public static class Product {
        private String productId;
        private String name;
        private double price;
        private int stock;

        public Product() {}

        public Product(String productId, String name, double price, int stock) {
            this.productId = productId;
            this.name = name;
            this.price = price;
            this.stock = stock;
        }

        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }

        public int getStock() { return stock; }
        public void setStock(int stock) { this.stock = stock; }
    }

    private List<Product> productDatabase = new ArrayList<>() {{
        add(new Product("P001", "Laptop Dell XPS", 25000000, 10));
        add(new Product("P002", "Logitech Mouse", 500000, 50));
        add(new Product("P003", "Keychron Keyboard", 2500000, 20));
    }};

    private Optional<Product> findProductById(String productId) {
        return productDatabase.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(productDatabase, HttpStatus.OK);
    }

    @PutMapping("/products/{productId}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable String productId,
            @RequestBody Product updatedProduct) {

        Optional<Product> existingProductOpt = findProductById(productId);

        if (existingProductOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(null);
        }

        productDatabase.remove(existingProductOpt.get());

        Product productToUpdate = new Product(
                productId,
                updatedProduct.getName(),
                updatedProduct.getPrice(),
                updatedProduct.getStock()
        );

        productDatabase.add(productToUpdate);

        return ResponseEntity.ok(productToUpdate);
    }

    @DeleteMapping("/products/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable String productId) {

        Optional<Product> existingProductOpt = findProductById(productId);

        if (existingProductOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Sản phẩm có ID " + productId + " khong tồn tại");
        }

        productDatabase.remove(existingProductOpt.get());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Sản phẩm có ID " + productId + " đa xóa thành công1!");
    }
}