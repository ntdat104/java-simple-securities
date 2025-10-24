package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum OrderStatusEnum implements PersistableEnum<Integer> {
    OPEN(1, "OPEN"),
    FILLED(2, "FILLED"),
    CANCELLED(3, "CANCELLED");

    private final Integer id;
    private final String value;

    OrderStatusEnum(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, OrderStatusEnum> buildLookupMap(Function<OrderStatusEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, OrderStatusEnum> ID_MAP = buildLookupMap(OrderStatusEnum::getId);
    private static final Map<String, OrderStatusEnum> VALUE_MAP = buildLookupMap(OrderStatusEnum::getValue);

    // --- Lookup methods ---
    public static OrderStatusEnum findById(Integer id, OrderStatusEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static OrderStatusEnum findById(Integer id) {
        return findById(id, null);
    }

    public static OrderStatusEnum findByValue(String value, OrderStatusEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static OrderStatusEnum findByValue(String value) {
        return findByValue(value, null);
    }
}
