package com.onemount.java_simple_securities.application.enums;

import lombok.Getter;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
public enum OrderTypeEnum implements PersistableEnum<Integer> {
    LIMIT(1, "LIMIT", "Order to buy/sell at a fixed price you set.", "Lệnh mua/bán tại giá cố định do bạn đặt."),
    MARKET(2, "MARKET", "Order to buy/sell immediately at the market price.", "Lệnh mua/bán ngay theo giá thị trường."),
    STOP_LOSS(3, "STOP_LOSS", "Automatic sell/buy when price hits stop-loss, executed as MARKET.", "Lệnh bán/mua tự động khi giá chạm mức cắt lỗ, khớp MARKET."),
    STOP_LOSS_LIMIT(4, "STOP_LOSS_LIMIT", "Stop-loss order executed as LIMIT when price hits stop.", "Lệnh cắt lỗ, khớp LIMIT khi giá chạm mức stop."),
    TAKE_PROFIT(5, "TAKE_PROFIT", "Automatic sell/buy to take profit, executed as MARKET.", "Lệnh bán/mua tự động chốt lời, khớp MARKET."),
    TAKE_PROFIT_LIMIT(6, "TAKE_PROFIT_LIMIT", "Take-profit order executed as LIMIT when price hits target.", "Lệnh chốt lời, khớp LIMIT khi giá chạm mức take profit."),
    LIMIT_MAKER(7, "LIMIT_MAKER", "LIMIT order that only adds to the order book, never matches immediately (avoids taker fees).", "Lệnh LIMIT chỉ thêm vào sổ lệnh, không khớp ngay để tránh phí taker.");

    private final Integer id;
    private final String value;
    private final String desc;
    private final String descVi;

    OrderTypeEnum(Integer id, String value, String desc, String descVi) {
        this.id = id;
        this.value = value;
        this.desc = desc;
        this.descVi = descVi;
    }

    // --- Generic map builder ---
    private static <K> Map<K, OrderTypeEnum> buildLookupMap(Function<OrderTypeEnum, K> keyExtractor) {
        return Stream.of(values())
                .collect(Collectors.toUnmodifiableMap(keyExtractor, Function.identity()));
    }

    // --- Static immutable lookup maps ---
    private static final Map<Integer, OrderTypeEnum> ID_MAP = buildLookupMap(OrderTypeEnum::getId);
    private static final Map<String, OrderTypeEnum> VALUE_MAP = buildLookupMap(OrderTypeEnum::getValue);

    // --- Lookup methods ---
    public static OrderTypeEnum findById(Integer id, OrderTypeEnum defaultValue) {
        return ID_MAP.getOrDefault(id, defaultValue);
    }

    public static OrderTypeEnum findById(Integer id) {
        return findById(id, null);
    }

    public static OrderTypeEnum findByValue(String value, OrderTypeEnum defaultValue) {
        return VALUE_MAP.getOrDefault(value, defaultValue);
    }

    public static OrderTypeEnum findByValue(String value) {
        return findByValue(value, null);
    }
}
