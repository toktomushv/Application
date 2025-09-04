package kg.avo.app.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class PaymentRequest {
    private Long orderId;
    private Long userId;
    private Integer amount;
    private String method;
    private Long cardId;
}
