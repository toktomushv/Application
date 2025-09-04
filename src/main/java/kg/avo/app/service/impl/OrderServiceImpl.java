package kg.avo.app.service.impl;

import kg.avo.app.dto.OrderDto;
import kg.avo.app.dto.OrderItemDto;
import kg.avo.app.model.*;
import kg.avo.app.repository.*;
import kg.avo.app.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CompanyRepository companyRepository;
    private final OrderItemRepository orderItemRepository;

    @Override
    public OrderDto createOrder(OrderDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Company company = companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        Order order = Order.builder()
                .user(user)
                .company(company)
                .status("NEW")
                .totalPrice(0)
                .build();
        order = orderRepository.save(order);

        int totalPrice = 0;
        for (OrderItemDto itemDto : dto.getItems()) {
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderItem item = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemDto.getQuantity())
                    .price(product.getPrice() * itemDto.getQuantity())
                    .build();
            orderItemRepository.save(item);
            totalPrice += item.getPrice();

        }
        order.setTotalPrice(totalPrice);
        order = orderRepository.save(order);
        return toDto(order);
    }

    @Override
    public OrderDto getOrderById(Long id) {
        return toDto(orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found")));
    }

    @Override
    public List<OrderDto> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public OrderDto updateStatus(Long id, String status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return toDto(orderRepository.save(order));
    }

        private OrderDto toDto(Order order) {
//        List<OrderItemDto> items = order.getItems() != null
//                ? order.getItems().stream().map(this::toItemDto).collect(Collectors.toList())
//                : List.of();

        return OrderDto.builder()
                .id(order.getId())
                .userId(order.getUser().getId())
                .companyId(order.getCompany().getId())
                .status(order.getStatus())
                .totalPrice(order.getTotalPrice())
                .createdAt(order.getCreatedAt())
//                .items(items)
                .build();
    }
            private OrderItemDto toItemDto(OrderItem item) {
            return OrderItemDto.builder()
            .id(item.getId())
            .productId(item.getProduct().getId())
            .quantity(item.getQuantity())
            .price(item.getPrice())
            .build();
}

}
