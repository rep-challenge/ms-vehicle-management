package com.github.repchallenge.msvehiclemanagement.payments.controller.factory.impl;

import com.mercadopago.client.payment.PaymentClient;

public interface PaymentClientFactoryImpl {
    public PaymentClient createPaymentClient();
}
