package com.github.repchallenge.msvehiclemanagement.adapters.repositories.doubles;

import com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.contracts.PaymentsRepository;
import com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.models.MongoPayment;
import lombok.NoArgsConstructor;

import java.util.Optional;

@NoArgsConstructor
public final class InMemoryMongoPaymentsRepository implements PaymentsRepository {

    @Override
    public MongoPayment create(final MongoPayment mongoPayment) {
        return mongoPayment;
    }

    @Override
    public Optional<MongoPayment> findById(final String id) {
        return Optional.empty();
    }
}
