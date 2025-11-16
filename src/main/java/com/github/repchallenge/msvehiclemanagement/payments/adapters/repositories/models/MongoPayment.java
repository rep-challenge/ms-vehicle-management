package com.github.repchallenge.msvehiclemanagement.payments.adapters.repositories.models;

import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.VehicleManagementPayment;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collation = "payments")
public class MongoPayment {

    @Id
    @Getter
    public String id;

    public static MongoPayment from(final VehicleManagementPayment payment) {
        return MongoPayment.builder().id(payment.id()).build();
    }

    public VehicleManagementPayment toDomain() {
        return VehicleManagementPayment.builder().id(this.id).build();
    }
}
