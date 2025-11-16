package com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways;

import com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways.interfaces.OrderPort;
import com.github.repchallenge.msvehiclemanagement.payments.core.entities.OrderVehicle;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
public class OrderAdapter implements OrderPort {

  @Override
  public Optional<OrderVehicle> getById(final String orderId) {
    return Optional.empty();
  }

  @Override
  public void update(final OrderVehicle order) {}
}
