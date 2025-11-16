package com.github.repchallenge.msvehiclemanagement.payments.core.usecase.interfaces;

import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.VehicleManagementPayment;

import java.util.Optional;

public interface GetPaymentUseCase {

  Optional<VehicleManagementPayment> get(String paymentId);
}
