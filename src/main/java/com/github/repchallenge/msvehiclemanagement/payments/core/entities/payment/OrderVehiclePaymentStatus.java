package com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class OrderVehiclePaymentStatus {
  public UUID externalOrderId;
  public String paymentStatus;
}
