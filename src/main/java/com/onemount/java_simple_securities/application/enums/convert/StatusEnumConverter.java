package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.StatusEnum;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class StatusEnumConverter extends AbstractEnumConverter<StatusEnum> {
    public StatusEnumConverter() {
        super(StatusEnum.class);
    }
}
