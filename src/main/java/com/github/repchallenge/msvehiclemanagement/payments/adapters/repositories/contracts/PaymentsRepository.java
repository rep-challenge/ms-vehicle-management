package com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.contracts;

import com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.models.MongoPayment;

import java.util.Optional;

public interface PaymentsRepository {

    MongoPayment create(MongoPayment payment);
    Optional<MongoPayment> findById(String id);
}
