package faas_platform.controllers;

import faas_platform.dto.ProductRequest;
import faas_platform.dto.ProductResponse;
import faas_platform.services.ProductService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PreAuthorize("hasRole('FARMER')")
    @PostMapping
    public ProductResponse createProduct(@RequestBody ProductRequest request,
                                 Authentication authentication) {

        String email = authentication.getName();

        return productService.createProduct(email, request);
    }
    @GetMapping
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }
    @GetMapping("/me")
    public List<ProductResponse> getMyProducts(Authentication authentication) {

        String email = authentication.getName();

        return productService.getProductsByOwner(email);
    }
    @PreAuthorize("hasRole('FARMER')")
    @PutMapping("/{id}")
    public ProductResponse updateProduct(
            @PathVariable Long id,
            @RequestBody ProductRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        return productService.updateProduct(id, email, request);
    }
    @PreAuthorize("hasRole('FARMER')")
    @DeleteMapping("/{id}")
    public void deleteProduct(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        productService.deleteProduct(id, email);
    }
}
