package kg.avo.app.service.impl;

import kg.avo.app.dto.OrderItemDto;
import kg.avo.app.model.Order;
import kg.avo.app.model.OrderItem;
import kg.avo.app.model.Product;
import kg.avo.app.repository.OrderItemRepository;
import kg.avo.app.repository.OrderRepository;
import kg.avo.app.repository.ProductRepository;
import kg.avo.app.service.OrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderItemServiceImpl implements OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Override
    public OrderItemDto addItem(Long orderId, OrderItemDto dto) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        OrderItem orderItem = OrderItem.builder()
                .order(order)
                .product(product)
                .quantity(dto.getQuantity())
                .price(product.getPrice() * dto.getQuantity())
                .build();

        return toDto(orderItemRepository.save(orderItem));
    }

    @Override
    public OrderItemDto updateItem(Long itemId, int quantity) {
        OrderItem item = orderItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        item.setQuantity(quantity);
        item.setPrice(item.getProduct().getPrice() * quantity);
        return toDto(orderItemRepository.save(item));
    }

    @Override
    public void removeItem(Long itemId) {
        orderItemRepository.deleteById(itemId);

    }

    @Override
    public List<OrderItemDto> getItemsByOrder(Long orderId) {
        return orderItemRepository.findAll()
                .stream()
                .filter(i -> i.getOrder().getId().equals(orderId))
                .map(this::toDto)
                .collect(Collectors.toList());
    }


    private OrderItemDto toDto(OrderItem item) {
        return OrderItemDto.builder()
                .id(item.getId())
                .productId(item.getProduct().getId())
                .quantity(item.getQuantity())
                .price(item.getPrice())
                .build();
    }
}
