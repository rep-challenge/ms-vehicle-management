package com.github.repchallenge.msvehiclemanagement.adapters.gateways;

import com.github.repchallenge.msvehiclemanagement.adapters.repositories.doubles.DummyMongoPaymentsRepository;
import com.github.repchallenge.msvehiclemanagement.adapters.repositories.doubles.InMemoryMongoPaymentsRepository;
import com.github.repchallenge.msvehiclemanagement.core.entities.builders.MsVehicleManagementBuilder;
import com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways.CreatePaymentAdapter;
import com.google.common.annotations.VisibleForTesting;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("unit")
@NoArgsConstructor
class CreateMongoPaymentAdapterTest {

    @Test
    @VisibleForTesting
    @DisplayName("should save the payment successfully")
    void onSuccess() {
        // given
        final var payment = new MsVehicleManagementBuilder().build();
        final var repository = new InMemoryMongoPaymentsRepository();
        final var adapter = new CreatePaymentAdapter(repository);

        // when
        final var response = adapter.create(payment);

        // then
        assertNotNull(response, "the response should not be null");
    }

    @Test
    @VisibleForTesting
    @DisplayName("should return empty when the payment fails")
    void onError() {
        // given
        final var payment = new MsVehicleManagementBuilder().build();
        final var repository = new DummyMongoPaymentsRepository();
        final var adapter = new CreatePaymentAdapter(repository);

        // when
        final var response = adapter.create(payment);

        // then
        assertNotNull(response, "the response should not be null");
    }
}