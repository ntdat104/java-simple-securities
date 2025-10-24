package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.MarginPositionStatusEnum;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class MarginPositionStatusEnumConverter extends AbstractEnumConverter<MarginPositionStatusEnum> {
    public MarginPositionStatusEnumConverter() {
        super(MarginPositionStatusEnum.class);
    }
}
