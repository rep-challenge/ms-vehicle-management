package com.github.repchallenge.msvehiclemanagement.payments.core.usecase.interfaces;

import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.VehicleManagementPayment;
import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.PaymentNotification;

import java.util.Optional;

public interface PaymentUseCase {

  Optional<VehicleManagementPayment> get(String paymentId);

  Optional<VehicleManagementPayment> create(PaymentNotification payment);

  void updatePaymentStatus(PaymentNotification notification);
}
