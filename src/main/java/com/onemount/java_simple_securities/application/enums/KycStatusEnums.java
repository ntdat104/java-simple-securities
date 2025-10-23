package com.onemount.java_simple_securities.application.enums;

import jakarta.persistence.Converter;
import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Converter(autoApply = true)
class KycStatusEnumConverter extends AbstractEnumConverter<KycStatusEnums> {
    public KycStatusEnumConverter() {
        super(KycStatusEnums.class);
    }
}

@Getter
public enum KycStatusEnums implements PersistableEnum<Integer> {
    UN_VERIFY(0, "UN_VERIFY"),
    VERIFY(1, "VERIFY");

    private final Integer id;
    private final String value;

    KycStatusEnums(Integer id, String value) {
        this.id = id;
        this.value = value;
    }

    // --- Generic map builder ---
    private static <K> Map<K, KycStatusEnums> buildLookupMap(Function<KycStatusEnums, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, KycStatusEnums> ID_MAP = buildLookupMap(KycStatusEnums::getId);
    private static final Map<String, KycStatusEnums> VALUE_MAP = buildLookupMap(KycStatusEnums::getValue);

    // --- Lookup methods ---
    public static KycStatusEnums findById(Integer id, KycStatusEnums defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static KycStatusEnums findById(Integer id) {
        return findById(id, null);
    }

    public static KycStatusEnums findByValue(String value, KycStatusEnums defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static KycStatusEnums findByValue(String value) {
        return findByValue(value, null);
    }
}
