package kg.avo.app.service;

import kg.avo.app.dto.OrderDto;
import java.util.List;

public interface OrderService {

    OrderDto createOrder(OrderDto dto);
    OrderDto getOrderById(Long id);
    List<OrderDto> getOrdersByUser(Long userId);
    OrderDto updateStatus(Long id, String status);


}
