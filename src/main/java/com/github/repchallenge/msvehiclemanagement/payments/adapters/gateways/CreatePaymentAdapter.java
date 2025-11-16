package com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways;

import com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways.interfaces.CreatePaymentPort;
import com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.contracts.PaymentsRepository;
import com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.models.MongoPayment;
import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.VehicleManagementPayment;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CreatePaymentAdapter implements CreatePaymentPort {
    private final PaymentsRepository repository;

    public CreatePaymentAdapter(final PaymentsRepository paymentsRepository) {
        repository = paymentsRepository;
    }

  @Override
  public Optional<VehicleManagementPayment> create(final VehicleManagementPayment vehicleManagementPayment) {
        try {
            final var dbEntity = MongoPayment.from(vehicleManagementPayment);
            final var payment = repository.create(dbEntity);
            return Optional.of(payment.toDomain());
        } catch (Exception e) {
            return Optional.empty();
        }
  }
}
