package com.bavaghna.orderapi.rest.dto;

import com.bavaghna.orderapi.order.Order;
import com.bavaghna.orderapi.security.Role;
import com.bavaghna.orderapi.user.User;
import java.time.Instant;
import java.util.List;

public record UserDto(
    Long id, String username, String name, String email, Role role, List<OrderDto> orders) {

  public record OrderDto(String id, String description, Instant createdAt) {

    public static OrderDto from(Order order) {
      return new OrderDto(order.getId(), order.getDescription(), order.getCreatedAt());
    }
  }

  public static UserDto from(User user) {
    List<OrderDto> orders = user.getOrders().stream().map(OrderDto::from).toList();

    return new UserDto(
        user.getId(), user.getUsername(), user.getName(), user.getEmail(), user.getRole(), orders);
  }
}
