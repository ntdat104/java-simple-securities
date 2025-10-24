package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum StatusEnum implements PersistableEnum<Integer> {
    ACTIVE(1, "ACTIVE"),
    INACTIVE(2, "INACTIVE");

    private final Integer id;
    private final String value;

    StatusEnum(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, StatusEnum> buildLookupMap(Function<StatusEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, StatusEnum> ID_MAP = buildLookupMap(StatusEnum::getId);
    private static final Map<String, StatusEnum> VALUE_MAP = buildLookupMap(StatusEnum::getValue);

    // --- Lookup methods ---
    public static StatusEnum findById(Integer id, StatusEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static StatusEnum findById(Integer id) {
        return findById(id, null);
    }

    public static StatusEnum findByValue(String value, StatusEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static StatusEnum findByValue(String value) {
        return findByValue(value, null);
    }
}
