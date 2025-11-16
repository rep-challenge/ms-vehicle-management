package com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories;

import com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.contracts.PaymentsRepository;
import com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.models.MongoPayment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MongoPaymentsRepository
    extends PaymentsRepository, MongoRepository<MongoPayment, String> {

    @Override
    default MongoPayment create(final MongoPayment payment) {
        return this.save(payment);
    }
}
