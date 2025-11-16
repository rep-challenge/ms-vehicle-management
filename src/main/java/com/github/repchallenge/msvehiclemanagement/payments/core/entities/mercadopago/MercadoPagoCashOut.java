package com.github.repchallenge.msvehiclemanagement.payments.core.entities.mercadopago;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class MercadoPagoCashOut {
  private BigDecimal amount;
}
