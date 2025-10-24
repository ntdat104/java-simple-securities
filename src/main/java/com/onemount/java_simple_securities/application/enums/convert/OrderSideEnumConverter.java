package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.OrderSideEnum;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class OrderSideEnumConverter extends AbstractEnumConverter<OrderSideEnum> {
    public OrderSideEnumConverter() {
        super(OrderSideEnum.class);
    }
}
