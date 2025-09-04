package kg.avo.app.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderItemDto {
    private Long id;
    private Long productId;
    private Integer quantity;
    private Integer price;
}