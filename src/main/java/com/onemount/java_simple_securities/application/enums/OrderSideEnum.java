package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum OrderSideEnum implements PersistableEnum<Integer> {
    BUY(1, "BUY"),
    SELL(2, "SELL");

    private final Integer id;
    private final String value;

    OrderSideEnum(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, OrderSideEnum> buildLookupMap(Function<OrderSideEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, OrderSideEnum> ID_MAP = buildLookupMap(OrderSideEnum::getId);
    private static final Map<String, OrderSideEnum> VALUE_MAP = buildLookupMap(OrderSideEnum::getValue);

    // --- Lookup methods ---
    public static OrderSideEnum findById(Integer id, OrderSideEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static OrderSideEnum findById(Integer id) {
        return findById(id, null);
    }

    public static OrderSideEnum findByValue(String value, OrderSideEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static OrderSideEnum findByValue(String value) {
        return findByValue(value, null);
    }
}
