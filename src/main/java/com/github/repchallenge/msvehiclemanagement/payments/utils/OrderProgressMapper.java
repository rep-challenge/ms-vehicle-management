package com.github.repchallenge.msvehiclemanagement.payments.utils;

import com.github.repchallenge.msvehiclemanagement.payments.core.entities.enums.OrderProgress;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderProgressMapper {
  OrderProgress toOrderProgress(OrderProgress orderProgress);
}
