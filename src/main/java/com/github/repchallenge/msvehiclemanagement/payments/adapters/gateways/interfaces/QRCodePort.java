package com.github.repchallenge.msvehiclemanagement.payments.adapters.gateways.interfaces;

import com.google.zxing.WriterException;

import java.io.IOException;

public interface QRCodePort {
  byte[] generateQRCodeImage(String text, int width, int height)
      throws WriterException, IOException;
}
