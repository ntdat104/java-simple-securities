package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum OrderTypeEnum implements PersistableEnum<Integer> {
    LIMIT(1, "LIMIT"),
    MARKET(2, "MARKET");

    private final Integer id;
    private final String value;

    OrderTypeEnum(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, OrderTypeEnum> buildLookupMap(Function<OrderTypeEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, OrderTypeEnum> ID_MAP = buildLookupMap(OrderTypeEnum::getId);
    private static final Map<String, OrderTypeEnum> VALUE_MAP = buildLookupMap(OrderTypeEnum::getValue);

    // --- Lookup methods ---
    public static OrderTypeEnum findById(Integer id, OrderTypeEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static OrderTypeEnum findById(Integer id) {
        return findById(id, null);
    }

    public static OrderTypeEnum findByValue(String value, OrderTypeEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static OrderTypeEnum findByValue(String value) {
        return findByValue(value, null);
    }
}
