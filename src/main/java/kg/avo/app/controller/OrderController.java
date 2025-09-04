package kg.avo.app.controller;

import kg.avo.app.dto.OrderDto;
import kg.avo.app.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping public OrderDto create(@RequestBody OrderDto dto) {
        return orderService.createOrder(dto);
    }
    @GetMapping("/{id}") public OrderDto get(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
    @GetMapping("/user/{userId}") public List<OrderDto> byUser(@PathVariable Long userId) {
        return orderService.getOrdersByUser(userId);
    }
    @PutMapping("/{id}/status") public OrderDto updateStatus(@PathVariable Long id, @RequestParam String status) {
        return orderService.updateStatus(id, status);
    }
}
