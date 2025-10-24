package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.OrderTypeEnum;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class OrderTypeEnumConverter extends AbstractEnumConverter<OrderTypeEnum> {
    public OrderTypeEnumConverter() {
        super(OrderTypeEnum.class);
    }
}
