package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.ActionEnum;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
class ActionEnumConverter extends AbstractEnumConverter<ActionEnum> {
    public ActionEnumConverter() {
        super(ActionEnum.class);
    }
}
