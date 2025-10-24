package com.onemount.java_simple_securities.domain.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
@Entity
@Table(name = "trades", indexes = {
        @Index(columnList = "user_id"),
        @Index(columnList = "market_id"),
        @Index(columnList = "side"),
        @Index(columnList = "type"),
        @Index(columnList = "order_status")
})
public class Trade extends AbstractModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "buy_order_id", nullable = false)
    private Long buyOrderId;

    @Column(name = "sell_order_id", nullable = false)
    private Long sellOrderId;

    @Column(name = "price", nullable = false)
    private Double price;

    @Column(name = "quantity", nullable = false)
    private Double quantity;

    @Column(name = "fee", nullable = false)
    private Double fee;

    @Column(name = "trade_time", nullable = false)
    private Date tradeTime;

}