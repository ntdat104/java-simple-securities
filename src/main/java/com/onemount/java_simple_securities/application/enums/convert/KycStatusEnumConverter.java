package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.KycStatusEnum;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class KycStatusEnumConverter extends AbstractEnumConverter<KycStatusEnum> {
    public KycStatusEnumConverter() {
        super(KycStatusEnum.class);
    }
}
