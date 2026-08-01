package e_commerce.codes.controller;

import e_commerce.codes.dto.CreateOrderRequest;
import e_commerce.codes.dto.OrderDto;
import e_commerce.codes.entity.Order;
import e_commerce.codes.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDto> createOrder(@RequestBody CreateOrderRequest orderRequest){
        OrderDto order =orderService.createOrder(orderRequest);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/{orderNo}")
    public ResponseEntity<OrderDto> getOrder(@PathVariable String orderNo){
        OrderDto order = orderService.getOrder(orderNo);
        return ResponseEntity.ok(order);
    }

}
