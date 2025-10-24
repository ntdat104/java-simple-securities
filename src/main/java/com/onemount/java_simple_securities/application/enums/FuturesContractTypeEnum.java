package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum FuturesContractTypeEnum implements PersistableEnum<Integer> {
    PERPETUAL(1, "PERPETUAL"),
    QUARTERLY(2, "QUARTERLY");

    private final Integer id;
    private final String value;

    FuturesContractTypeEnum(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, FuturesContractTypeEnum> buildLookupMap(Function<FuturesContractTypeEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, FuturesContractTypeEnum> ID_MAP = buildLookupMap(FuturesContractTypeEnum::getId);
    private static final Map<String, FuturesContractTypeEnum> VALUE_MAP = buildLookupMap(FuturesContractTypeEnum::getValue);

    // --- Lookup methods ---
    public static FuturesContractTypeEnum findById(Integer id, FuturesContractTypeEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static FuturesContractTypeEnum findById(Integer id) {
        return findById(id, null);
    }

    public static FuturesContractTypeEnum findByValue(String value, FuturesContractTypeEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static FuturesContractTypeEnum findByValue(String value) {
        return findByValue(value, null);
    }
}
