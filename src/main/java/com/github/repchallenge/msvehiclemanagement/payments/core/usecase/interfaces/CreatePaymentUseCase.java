package com.github.repchallenge.msvehiclemanagement.payments.core.usecase.interfaces;

import com.github.repchallenge.msvehiclemanagement.payments.controller.dto.WebhookDto;
import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.VehicleManagementPayment;
import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.PaymentNotification;
import com.mercadopago.exceptions.MPApiException;
import com.mercadopago.exceptions.MPException;

import java.util.Optional;

public interface CreatePaymentUseCase {

    Optional<VehicleManagementPayment> create(PaymentNotification input);
    boolean webhook(WebhookDto webhookDto) throws MPException, MPApiException;

}
