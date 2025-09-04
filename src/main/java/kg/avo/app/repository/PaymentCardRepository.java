package kg.avo.app.repository;

import kg.avo.app.model.PaymentCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentCardRepository extends JpaRepository<PaymentCard,Long> {
    Optional<PaymentCard> findByUserId(Long userId);
}
