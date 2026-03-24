package com.hospital.canteen.service;

import com.hospital.canteen.dto.OrderDtos;
import com.hospital.canteen.entity.*;
import com.hospital.canteen.entity.enums.OrderStatus;
import com.hospital.canteen.entity.enums.PatientType;
import com.hospital.canteen.entity.enums.UserRole;
import com.hospital.canteen.exception.InvalidOperationException;
import com.hospital.canteen.exception.ResourceNotFoundException;
import com.hospital.canteen.repository.FoodMenuRepository;
import com.hospital.canteen.repository.OrderRepository;
import com.hospital.canteen.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final FoodMenuRepository foodMenuRepository;
    private final PatientRepository patientRepository;
    private final RoleValidationService roleValidationService;

    @Transactional
    public OrderDtos.OrderResponse placeOrder(OrderDtos.PlaceOrderRequest request) {
        User user = roleValidationService.requireUser(request.getUserId());

        Patient patient = null;
        if (request.getPatientId() != null) {
            patient = patientRepository.findById(request.getPatientId())
                    .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + request.getPatientId()));
            if (patient.getType() == PatientType.ICU) {
                throw new InvalidOperationException("ICU patients cannot place normal food orders");
            }
        }

        Order order = new Order();
        order.setUser(user);
        order.setPatient(patient);
        order.setStatus(OrderStatus.PREPARING);

        List<OrderItem> items = new ArrayList<>();
        BigDecimal totalPrice = BigDecimal.ZERO;

        for (OrderDtos.OrderItemRequest itemRequest : request.getItems()) {
            FoodMenu food = foodMenuRepository.findById(itemRequest.getFoodId())
                    .orElseThrow(() -> new ResourceNotFoundException("Food item not found with id: " + itemRequest.getFoodId()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setFood(food);
            orderItem.setQuantity(itemRequest.getQuantity());
            items.add(orderItem);

            BigDecimal lineAmount = food.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            totalPrice = totalPrice.add(lineAmount);
        }

        order.setItems(items);
        order.setTotalPrice(totalPrice);
        Order saved = orderRepository.save(order);
        return mapOrder(saved);
    }

    public List<OrderDtos.OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream().map(this::mapOrder).toList();
    }

    @Transactional
    public OrderDtos.OrderResponse updateOrderStatus(Long orderId, OrderDtos.UpdateOrderStatusRequest request) {
        roleValidationService.requireRole(request.getStaffUserId(), UserRole.STAFF);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + orderId));

        validateStatusTransition(order.getStatus(), request.getStatus());
        order.setStatus(request.getStatus());
        return mapOrder(orderRepository.save(order));
    }

    private void validateStatusTransition(OrderStatus current, OrderStatus next) {
        if (current == next) {
            return;
        }
        boolean valid = (current == OrderStatus.PREPARING && next == OrderStatus.READY)
                || (current == OrderStatus.READY && next == OrderStatus.DELIVERED);
        if (!valid) {
            throw new InvalidOperationException(
                    "Invalid status transition. Allowed flow: PREPARING -> READY -> DELIVERED");
        }
    }

    private OrderDtos.OrderResponse mapOrder(Order order) {
        OrderDtos.OrderResponse response = new OrderDtos.OrderResponse();
        response.setId(order.getId());
        response.setUserId(order.getUser().getId());
        response.setPatientId(order.getPatient() != null ? order.getPatient().getId() : null);
        response.setStatus(order.getStatus());
        response.setTotalPrice(order.getTotalPrice());
        response.setItems(order.getItems().stream().map(item -> {
            OrderDtos.OrderItemResponse itemResponse = new OrderDtos.OrderItemResponse();
            itemResponse.setId(item.getId());
            itemResponse.setFoodId(item.getFood().getId());
            itemResponse.setFoodName(item.getFood().getName());
            itemResponse.setQuantity(item.getQuantity());
            itemResponse.setLineAmount(
                    item.getFood().getPrice().multiply(BigDecimal.valueOf(item.getQuantity()))
            );
            return itemResponse;
        }).toList());
        return response;
    }
}
