package kg.avo.app.controller;

import kg.avo.app.dto.OrderItemDto;
import kg.avo.app.service.OrderItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/order-items")
public class OrderItemController {
    private final OrderItemService orderItemService;

    @PostMapping("/{orderId}") public OrderItemDto add(@PathVariable Long orderId, @RequestBody OrderItemDto dto) {
        return orderItemService.addItem(orderId, dto);
    }
    @PutMapping("/{itemId}") public OrderItemDto update(@PathVariable Long itemId, @RequestParam int quantity) {
        return orderItemService.updateItem(itemId, quantity);
    }
    @DeleteMapping("/{itemId}") public void delete(@PathVariable Long itemId) {
        orderItemService.removeItem(itemId);
    }
    @GetMapping("/by-order/{orderId}") public List<OrderItemDto> list(@PathVariable Long orderId) {
        return orderItemService.getItemsByOrder(orderId);
    }
}
