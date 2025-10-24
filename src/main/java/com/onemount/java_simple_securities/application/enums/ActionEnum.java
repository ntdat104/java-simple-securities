package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum ActionEnum implements PersistableEnum<Integer> {
    CREATE_ORDER(1, "CREATE_ORDER"),
    WITHDRAW(2, "WITHDRAW"),
    LOGIN(3, "LOGIN");

    private final Integer id;
    private final String value;

    ActionEnum(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, ActionEnum> buildLookupMap(Function<ActionEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, ActionEnum> ID_MAP = buildLookupMap(ActionEnum::getId);
    private static final Map<String, ActionEnum> VALUE_MAP = buildLookupMap(ActionEnum::getValue);

    // --- Lookup methods ---
    public static ActionEnum findById(Integer id, ActionEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static ActionEnum findById(Integer id) {
        return findById(id, null);
    }

    public static ActionEnum findByValue(String value, ActionEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static ActionEnum findByValue(String value) {
        return findByValue(value, null);
    }
}
