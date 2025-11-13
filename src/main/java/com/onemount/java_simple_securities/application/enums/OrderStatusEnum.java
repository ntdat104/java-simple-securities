package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum OrderStatusEnum implements PersistableEnum<Integer> {

    // Updated Enum Constants ordered as requested with descriptions
    NEW(1, "NEW", "New order created.", "Lệnh mới được tạo."),
    PARTIALLY_FILLED(2, "PARTIALLY_FILLED", "The order has been partially filled.", "Lệnh đã được khớp một phần."),
    FILLED(3, "FILLED", "The order has been completely filled.", "Lệnh đã được khớp hoàn toàn."),
    CANCELED(4, "CANCELED", "The order has been canceled.", "Lệnh đã bị hủy."),
    PENDING_CANCEL(5, "PENDING_CANCEL", "A request to cancel the order is pending.", "Yêu cầu hủy lệnh đang chờ xử lý."),
    REJECTED(6, "REJECTED", "The order has been rejected.", "Lệnh đã bị từ chối."),
    EXPIRED(7, "EXPIRED", "The order has expired.", "Lệnh đã hết hạn.");

    private final Integer id;
    private final String value;
    private final String descEn;
    private final String descVi;

    OrderStatusEnum(Integer id, String value, String descEn, String descVi) {
        this.id = id;
        this.value = value;
        this.descEn = descEn;
        this.descVi = descVi;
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