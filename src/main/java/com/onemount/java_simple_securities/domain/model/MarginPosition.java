package com.onemount.java_simple_securities.domain.model;

import com.onemount.java_simple_securities.application.enums.MarginPositionSideEnum;
import com.onemount.java_simple_securities.application.enums.MarginPositionStatusEnum;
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
@Table(name = "margin_positions", indexes = {
        @Index(columnList = "user_id"),
        @Index(columnList = "market_id"),
        @Index(columnList = "side"),
        @Index(columnList = "margin_position_status")
})
public class MarginPosition extends AbstractModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "market_id", nullable = false)
    private String marketId;

    @Column(name = "side", nullable = false)
    private MarginPositionSideEnum side;

    @Column(name = "leverage", nullable = false)
    private Integer leverage;

    @Column(name = "entry_price", nullable = false)
    private Double entryPrice;

    @Column(name = "liquidation_price", nullable = false)
    private Double liquidationPrice;

    @Column(name = "margin_amount", nullable = false)
    private Double marginAmount;

    @Column(name = "unrealized_pnl", nullable = false)
    private Double unrealizedPnl;

    @Column(name = "margin_position_status", nullable = false)
    private MarginPositionStatusEnum marginPositionStatus;
}