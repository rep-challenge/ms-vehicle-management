package com.github.repchallenge.msvehiclemanagement.payments.core.usecase.interfaces;

import com.github.repchallenge.msvehiclemanagement.payments.core.entities.payment.PaymentNotification;

public interface UpdatePaymentUseCase {

  void updateStatus(PaymentNotification notification);
}
