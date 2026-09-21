package faas_platform.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class ProductResponse {

    private Long id;

    private String name;

    private String description;

    private Double price;

    private Integer quantity;

    private Long ownerId;

    private String ownerName;

    private LocalDateTime createdAt;
}