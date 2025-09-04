package kg.avo.app.service;

import kg.avo.app.dto.OrderItemDto;

import java.util.List;

public interface OrderItemService {
    OrderItemDto addItem(Long orderId, OrderItemDto dto);
    OrderItemDto updateItem(Long itemId, int quantity);
    void removeItem(Long itemId);
    List<OrderItemDto> getItemsByOrder(Long orderId);
}
