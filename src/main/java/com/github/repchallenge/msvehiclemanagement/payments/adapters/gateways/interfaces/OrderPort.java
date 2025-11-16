package com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways.interfaces;

import com.github.repchallenge.msvehiclemanagement.payments.core.entities.OrderVehicle;

import java.util.Optional;

public interface OrderPort {

  Optional<OrderVehicle> getById(String orderId);

  void update(OrderVehicle order);
}
