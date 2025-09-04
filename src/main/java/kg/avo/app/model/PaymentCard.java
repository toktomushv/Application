package kg.avo.app.model;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "payment_cards")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PaymentCard {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "user_id")
    private User user;

    private String maskedPan;
    private String type;
    private boolean active;
}
