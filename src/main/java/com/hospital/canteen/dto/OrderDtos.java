package com.hospital.canteen.dto;

import com.hospital.canteen.entity.enums.OrderStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

public class OrderDtos {

    @Data
    public static class OrderItemRequest {
        @NotNull
        private Long foodId;
        @NotNull
        @Min(1)
        private Integer quantity;
    }

    @Data
    public static class PlaceOrderRequest {
        @NotNull
        private Long userId;
        private Long patientId;
        @NotEmpty
        private List<OrderItemRequest> items;
    }

    @Data
    public static class UpdateOrderStatusRequest {
        @NotNull
        private Long staffUserId;
        @NotNull
        private OrderStatus status;
    }

    @Data
    public static class OrderItemResponse {
        private Long id;
        private Long foodId;
        private String foodName;
        private Integer quantity;
        private BigDecimal lineAmount;
    }

    @Data
    public static class OrderResponse {
        private Long id;
        private Long userId;
        private Long patientId;
        private BigDecimal totalPrice;
        private OrderStatus status;
        private List<OrderItemResponse> items;
    }
}
