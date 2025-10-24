package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum MarginPositionSideEnum implements PersistableEnum<Integer> {
    LONG(1, "LONG"),
    SHORT(2, "SHORT");

    private final Integer id;
    private final String value;

    MarginPositionSideEnum(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, MarginPositionSideEnum> buildLookupMap(Function<MarginPositionSideEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, MarginPositionSideEnum> ID_MAP = buildLookupMap(MarginPositionSideEnum::getId);
    private static final Map<String, MarginPositionSideEnum> VALUE_MAP = buildLookupMap(MarginPositionSideEnum::getValue);

    // --- Lookup methods ---
    public static MarginPositionSideEnum findById(Integer id, MarginPositionSideEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static MarginPositionSideEnum findById(Integer id) {
        return findById(id, null);
    }

    public static MarginPositionSideEnum findByValue(String value, MarginPositionSideEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static MarginPositionSideEnum findByValue(String value) {
        return findByValue(value, null);
    }
}
