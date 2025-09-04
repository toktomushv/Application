package kg.avo.app.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrderDto {
    private Long id;
    private Long userId;
    private Long companyId;
    private Integer totalPrice;
    private String status;
    private LocalDateTime createdAt;
    private List<OrderItemDto> items;
}