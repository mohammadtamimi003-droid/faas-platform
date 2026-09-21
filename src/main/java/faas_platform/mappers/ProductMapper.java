package faas_platform.mappers;

import faas_platform.dto.ProductRequest;
import faas_platform.dto.ProductResponse;
import faas_platform.models.Product;
import faas_platform.models.User;

import java.util.List;

public class ProductMapper {

    // DTO → Entity
    public static Product toEntity(ProductRequest request, User user) {
        Product product = new Product();

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setOwner(user);

        return product;
    }

    // Entity → DTO
    public static ProductResponse toResponse(Product product) {
        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setQuantity(product.getQuantity());

        response.setOwnerId(product.getOwner().getId());
        response.setOwnerName(product.getOwner().getName());

        response.setCreatedAt(product.getCreatedAt());

        return response;
    }

    // List mapping
    public static List<ProductResponse> toResponseList(List<Product> products) {
        return products.stream()
                .map(ProductMapper::toResponse)
                .toList();
    }
}