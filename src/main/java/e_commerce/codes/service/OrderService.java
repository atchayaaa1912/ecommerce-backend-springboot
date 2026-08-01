package e_commerce.codes.service;

import e_commerce.codes.dto.CreateOrderRequest;
import e_commerce.codes.dto.OrderDto;
import e_commerce.codes.dto.OrderItemDto;
import e_commerce.codes.entity.Order;
import e_commerce.codes.entity.OrderItem;
import e_commerce.codes.entity.Product;
import e_commerce.codes.repository.OrderRepository;
import e_commerce.codes.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    public OrderDto createOrder(CreateOrderRequest orderRequest){
        Order order=new Order();
        order.setStatus("PENDING");
        double totalItemsAmount =0;

        for(OrderItemDto item:orderRequest.getOrderItems()){
            OrderItem orderItem = new OrderItem();
            orderItem.setName(item.getName());
            orderItem.setPrice(item.getPrice());
            orderItem.setImage(item.getImage());
            orderItem.setQuantity(item.getQuantity());

            Product product=productRepository.findById(item.getProductId()).orElseThrow(()  -> new RuntimeException("Product Not Found"));
            orderItem.setProduct(product);
            totalItemsAmount+=item.getPrice()*item.getQuantity();

            order.getOrderItems().add(orderItem);

        }
        order.setTotalItemsAmount(totalItemsAmount);
        double totalAmount=0;
        double taxAmount=10;
        totalAmount=totalItemsAmount+taxAmount;
        order.setTotalAmount(totalAmount);
        order.setTaxAmount(taxAmount);
        order.setOrderNo(UUID.randomUUID().toString());
        Order savedOrder = orderRepository.save(order);
        return convertToDto(savedOrder);
    }

    public OrderDto getOrder(String orderNo){
        Order order = orderRepository.findByOrderNo(orderNo)
                .orElseThrow(() -> new RuntimeException("No order found with this order number."));

        return convertToDto(order);
    }

    public OrderDto convertToDto(Order order) {

        OrderDto dto = new OrderDto();

        dto.setOrderNo(order.getOrderNo());
        dto.setStatus(order.getStatus());
        dto.setTaxAmount(order.getTaxAmount());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setTotalItemsAmount(order.getTotalItemsAmount());

        List<OrderItemDto> items =
                order.getOrderItems()
                        .stream()
                        .map(item -> {

                            OrderItemDto dtoItem = new OrderItemDto();

                            dtoItem.setName(item.getName());
                            dtoItem.setImage(item.getImage());
                            dtoItem.setPrice(item.getPrice());
                            dtoItem.setQuantity(item.getQuantity());

                            return dtoItem;

                        }).toList();

        dto.setOrderItems(items);

        return dto;
    }



}
