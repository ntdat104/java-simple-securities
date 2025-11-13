package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.OrderTimeInForceEnum;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class OrderTimeInForceEnumConverter extends AbstractEnumConverter<OrderTimeInForceEnum> {
    public OrderTimeInForceEnumConverter() {
        super(OrderTimeInForceEnum.class);
    }
}
