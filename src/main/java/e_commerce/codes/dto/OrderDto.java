package e_commerce.codes.dto;

import java.util.List;

public class OrderDto {
    private String orderNo;
    private Double totalItemsAmount;
    private Double taxAmount;
    private Double totalAmount;
    private String status;

    private List<OrderItemDto> orderItems;

    public OrderDto() {

    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public Double getTotalItemsAmount() {
        return totalItemsAmount;
    }

    public void setTotalItemsAmount(Double totalItemsAmount) {
        this.totalItemsAmount = totalItemsAmount;
    }

    public Double getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(Double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<OrderItemDto> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemDto> orderItems) {
        this.orderItems = orderItems;
    }

    public OrderDto(String orderNo, Double totalItemsAmount, Double taxAmount, Double totalAmount, String status, List<OrderItemDto> orderItems) {
        this.orderNo = orderNo;
        this.totalItemsAmount = totalItemsAmount;
        this.taxAmount = taxAmount;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderItems = orderItems;
    }
}
