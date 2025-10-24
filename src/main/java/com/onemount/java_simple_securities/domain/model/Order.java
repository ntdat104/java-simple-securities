package com.onemount.java_simple_securities.domain.model;

import com.onemount.java_simple_securities.application.enums.OrderSideEnum;
import com.onemount.java_simple_securities.application.enums.OrderStatusEnum;
import com.onemount.java_simple_securities.application.enums.OrderTypeEnum;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
@Entity
@Table(name = "orders", indexes = {
        @Index(columnList = "user_id"),
        @Index(columnList = "market_id"),
        @Index(columnList = "side"),
        @Index(columnList = "type"),
        @Index(columnList = "order_status")
})
public class Order extends AbstractModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "market_id", nullable = false)
    private Long marketId;

    @Column(name = "side", nullable = false)
    private OrderSideEnum side;

    @Column(name = "type", nullable = false)
    private OrderTypeEnum type;

    @Column(name = "price", nullable = false)
    private Double price;

    @Column(name = "quantity", nullable = false)
    private Double quantity;

    @Column(name = "filled_quantity", nullable = false)
    private Double filledQuantity;

    @Column(name = "order_status", nullable = false)
    private OrderStatusEnum orderStatus;
}