package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.MarginPositionSideEnum;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class MarginPositionSideEnumConverter extends AbstractEnumConverter<MarginPositionSideEnum> {
    public MarginPositionSideEnumConverter() {
        super(MarginPositionSideEnum.class);
    }
}
