package org.csu.jpetstore.controller.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.csu.jpetstore.common.ApiResponse;
import org.csu.jpetstore.common.ResourceNotFoundException;
import org.csu.jpetstore.domain.Order;
import org.csu.jpetstore.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Order", description = "Order management APIs")
public class OrderApiController {
    @Autowired
    private OrderService orderService;

    @GetMapping
    @Operation(summary = "List orders, optionally filtered by userId")
    public ApiResponse<List<Order>> listOrders(@RequestParam(required = false) String userId) {
        if (userId != null && !userId.isEmpty()) {
            return ApiResponse.ok(orderService.getOrdersByUserID(userId));
        }
        return ApiResponse.ok(orderService.getOrders());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an order by ID")
    public ApiResponse<Order> getOrder(@PathVariable int id) {
        Order order = orderService.getOrder(id);
        if (order == null) {
            throw new ResourceNotFoundException("Order", id);
        }
        return ApiResponse.ok(order);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a new order")
    public ApiResponse<Order> createOrder(@RequestBody Order order) {
        orderService.addOrder(order);
        return ApiResponse.ok(order);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing order")
    public ApiResponse<Order> updateOrder(@PathVariable int id, @RequestBody Order order) {
        Order existing = orderService.getOrder(id);
        if (existing == null) {
            throw new ResourceNotFoundException("Order", id);
        }
        order.setOrderId(id);
        orderService.updateOrderById(id, order);
        return ApiResponse.ok(order);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an order")
    public ApiResponse<Void> deleteOrder(@PathVariable int id) {
        orderService.deleteOrder(id);
        return ApiResponse.ok();
    }

    @PutMapping("/{id}/ship")
    @Operation(summary = "Ship an order")
    public ApiResponse<String> shipOrder(@PathVariable int id, @RequestParam String username) {
        orderService.updateOrderStatusById(id, username);
        return ApiResponse.ok("Order shipped successfully");
    }
}
