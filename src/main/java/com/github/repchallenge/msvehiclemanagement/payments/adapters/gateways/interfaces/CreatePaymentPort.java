package com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways.interfaces;

import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.VehicleManagementPayment;

import java.util.Optional;

public interface CreatePaymentPort {

  Optional<VehicleManagementPayment> create(VehicleManagementPayment vehicleManagementPayment);
}
