package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.FuturesContractTypeEnum;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class FuturesContractTypeEnumConverter extends AbstractEnumConverter<FuturesContractTypeEnum> {
    public FuturesContractTypeEnumConverter() {
        super(FuturesContractTypeEnum.class);
    }
}
