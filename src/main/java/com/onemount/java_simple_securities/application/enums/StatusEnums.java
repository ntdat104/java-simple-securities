package com.onemount.java_simple_securities.application.enums;

import jakarta.persistence.Converter;
import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Converter(autoApply = true)
class StatusEnumsConverter extends AbstractEnumConverter<StatusEnums> {
    public StatusEnumsConverter() {
        super(StatusEnums.class);
    }
}

@Getter
public enum StatusEnums implements PersistableEnum<Integer> {
    ACTIVE(1, "ACTIVE"),
    INACTIVE(2, "INACTIVE");

    private final Integer id;
    private final String value;

    StatusEnums(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, StatusEnums> buildLookupMap(Function<StatusEnums, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, StatusEnums> ID_MAP = buildLookupMap(StatusEnums::getId);
    private static final Map<String, StatusEnums> VALUE_MAP = buildLookupMap(StatusEnums::getValue);

    // --- Lookup methods ---
    public static StatusEnums findById(Integer id, StatusEnums defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static StatusEnums findById(Integer id) {
        return findById(id, null);
    }

    public static StatusEnums findByValue(String value, StatusEnums defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static StatusEnums findByValue(String value) {
        return findByValue(value, null);
    }
}
