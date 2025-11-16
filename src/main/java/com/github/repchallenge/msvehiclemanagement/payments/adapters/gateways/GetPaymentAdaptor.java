package com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways;

import com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways.interfaces.GetPaymentPort;
import com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.contracts.PaymentsRepository;
import com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.models.MongoPayment;
import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.VehicleManagementPayment;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class GetPaymentAdaptor implements GetPaymentPort {
    private final PaymentsRepository repository;

    public GetPaymentAdaptor(final PaymentsRepository paymentsRepository) {
        repository = paymentsRepository;
    }

    @Override
    public Optional<VehicleManagementPayment> get(final String paymentId) {
        Optional<VehicleManagementPayment> entity;
        final var payment = repository.findById(paymentId);
        entity = payment.map(MongoPayment::toDomain);
        return entity;
    }
}
