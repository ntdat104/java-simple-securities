package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.OrderStatusEnum;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class OrderStatusEnumConverter extends AbstractEnumConverter<OrderStatusEnum> {
    public OrderStatusEnumConverter() {
        super(OrderStatusEnum.class);
    }
}
