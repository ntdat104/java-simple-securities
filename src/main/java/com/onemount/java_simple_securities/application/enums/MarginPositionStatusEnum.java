package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum MarginPositionStatusEnum implements PersistableEnum<Integer> {
    OPEN(1, "OPEN"),
    CLOSED(2, "CLOSED"),
    LIQUIDATED(3, "LIQUIDATED"),;

    private final Integer id;
    private final String value;

    MarginPositionStatusEnum(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, MarginPositionStatusEnum> buildLookupMap(Function<MarginPositionStatusEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, MarginPositionStatusEnum> ID_MAP = buildLookupMap(MarginPositionStatusEnum::getId);
    private static final Map<String, MarginPositionStatusEnum> VALUE_MAP = buildLookupMap(MarginPositionStatusEnum::getValue);

    // --- Lookup methods ---
    public static MarginPositionStatusEnum findById(Integer id, MarginPositionStatusEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static MarginPositionStatusEnum findById(Integer id) {
        return findById(id, null);
    }

    public static MarginPositionStatusEnum findByValue(String value, MarginPositionStatusEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static MarginPositionStatusEnum findByValue(String value) {
        return findByValue(value, null);
    }
}
