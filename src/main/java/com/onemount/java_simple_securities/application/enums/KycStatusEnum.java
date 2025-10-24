package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum KycStatusEnum implements PersistableEnum<Integer> {
    UN_VERIFY(0, "UN_VERIFY"),
    VERIFY(1, "VERIFY");

    private final Integer id;
    private final String value;

    KycStatusEnum(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, KycStatusEnum> buildLookupMap(Function<KycStatusEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, KycStatusEnum> ID_MAP = buildLookupMap(KycStatusEnum::getId);
    private static final Map<String, KycStatusEnum> VALUE_MAP = buildLookupMap(KycStatusEnum::getValue);

    // --- Lookup methods ---
    public static KycStatusEnum findById(Integer id, KycStatusEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static KycStatusEnum findById(Integer id) {
        return findById(id, null);
    }

    public static KycStatusEnum findByValue(String value, KycStatusEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static KycStatusEnum findByValue(String value) {
        return findByValue(value, null);
    }
}
