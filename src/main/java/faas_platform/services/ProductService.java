package faas_platform.services;

import faas_platform.dto.ProductRequest;
import faas_platform.dto.ProductResponse;
import faas_platform.mappers.ProductMapper;
import faas_platform.models.Product;
import faas_platform.models.User;
import faas_platform.repositories.ProductRepository;
import faas_platform.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public ProductService(ProductRepository productRepository,
                          UserRepository userRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }
    public ProductResponse createProduct(String email, ProductRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = ProductMapper.toEntity(request, user);

        Product saved = productRepository.save(product);

        return ProductMapper.toResponse(saved);
    }
    public List<ProductResponse> getAllProducts() {
        return ProductMapper.toResponseList(productRepository.findAll());
    }
    public List<ProductResponse> getProductsByOwner(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Product> products = productRepository.findByOwner(user);

        return ProductMapper.toResponseList(products);
    }
    public ProductResponse updateProduct(
            Long id,
            String email,
            ProductRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (!product.getOwner().getId().equals(user.getId())) {
            throw new RuntimeException("You are not allowed to modify this product");
        }

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());

        Product updatedProduct = productRepository.save(product);

        return ProductMapper.toResponse(updatedProduct);
    }
    public void deleteProduct(Long id, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (!product.getOwner().getId().equals(user.getId())) {
            throw new RuntimeException("You are not allowed to delete this product");
        }

        productRepository.delete(product);
    }
}
