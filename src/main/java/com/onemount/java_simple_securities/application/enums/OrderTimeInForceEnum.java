package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum OrderTimeInForceEnum implements PersistableEnum<Integer> {
    GTC(1, "GTC", "Good Til Canceled", "An order will be on the book unless the order is canceled.", "Lệnh sẽ mãi tồn tại cho đến khi được khớp hoặc bạn hủy thủ công. Đây là tùy chọn mặc định."),
    IOC(2, "IOC", "Immediate Or Cancel", "An order will try to fill the order as much as it can before the order expires.", "Lệnh sẽ khớp ngay lập tức toàn bộ hoặc một phần. Phần không khớp sẽ bị hủy ngay lập tức."),
    FOK(3, "FOK", "Fill or Kill", "An order will expire if the full order cannot be filled upon execution.", "Lệnh phải khớp toàn bộ ngay lập tức. Nếu không thể khớp toàn bộ, lệnh sẽ bị hủy toàn bộ.");

    private final Integer id;
    private final String value;
    private final String name;
    private final String desc;
    private final String descVi;

    OrderTimeInForceEnum(Integer id, String value, String name, String desc, String descVi) {
        this.id = id;
        this.value = value;
        this.name = name;
        this.desc = desc;
        this.descVi = descVi;
    }

    // --- Generic map builder ---
    private static <K> Map<K, OrderTimeInForceEnum> buildLookupMap(Function<OrderTimeInForceEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, OrderTimeInForceEnum> ID_MAP = buildLookupMap(OrderTimeInForceEnum::getId);
    private static final Map<String, OrderTimeInForceEnum> VALUE_MAP = buildLookupMap(OrderTimeInForceEnum::getValue);

    // --- Lookup methods ---
    public static OrderTimeInForceEnum findById(Integer id, OrderTimeInForceEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static OrderTimeInForceEnum findById(Integer id) {
        return findById(id, null);
    }

    public static OrderTimeInForceEnum findByValue(String value, OrderTimeInForceEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static OrderTimeInForceEnum findByValue(String value) {
        return findByValue(value, null);
    }
}

