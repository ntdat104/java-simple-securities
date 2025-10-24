package com.onemount.java_simple_securities.application.enums.convert;

import com.onemount.java_simple_securities.application.enums.PersistableEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Converter
public abstract class AbstractEnumConverter<E extends Enum<E> & PersistableEnum<Integer>>
        implements AttributeConverter<E, Integer> {

    private final Map<Integer, E> idToEnumMap;

    protected AbstractEnumConverter(Class<E> enumClass) {
        this.idToEnumMap = Stream.of(enumClass.getEnumConstants())
                .collect(Collectors.toMap(PersistableEnum::getId, Function.identity()));
    }

    @Override
    public Integer convertToDatabaseColumn(E attribute) {
        return attribute == null ? null : attribute.getId();
    }

    @Override
    public E convertToEntityAttribute(Integer dbData) {
        return dbData == null ? null : idToEnumMap.get(dbData);
    }
}
