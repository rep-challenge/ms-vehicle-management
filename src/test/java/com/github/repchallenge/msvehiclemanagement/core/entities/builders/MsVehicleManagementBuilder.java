package com.github.repchallenge.msvehiclemanagement.core.entities.builders;

import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.VehicleManagementPayment;

public final class MsVehicleManagementBuilder {

    public VehicleManagementPayment build() {
        return VehicleManagementPayment.builder().build();
    }
}
