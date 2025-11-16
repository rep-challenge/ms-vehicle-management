package com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways.interfaces;

import com.github.repchallenge.msvehiclemanagement.payments.core.entities.OrderVehicle;
import com.github.repchallenge.msvehiclemanagement.payments.core.entities.mercadopago.QRCodeData;
import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.VehicleManagementPayment;
import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.OrderVehiclePaymentStatus;
import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.PaymentNotification;

import java.util.Optional;
import java.util.UUID;

public interface MercadoPagoIntegrationPort {

  Optional<VehicleManagementPayment> create(PaymentNotification input);

  QRCodeData requestQrData(OrderVehicle order, UUID externalReference);

  Optional<OrderVehiclePaymentStatus> getOrderData(String paymentId);
}
