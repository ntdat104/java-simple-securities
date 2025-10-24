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
@Table(name = "liquidations", indexes = {
        @Index(columnList = "user_id"),
        @Index(columnList = "position_id")
})
public class Liquidation extends AbstractModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "position_id", nullable = false)
    private String positionId;

    @Column(name = "liquidation_price", nullable = false)
    private Double liquidationPrice;

    @Column(name = "executed_at", nullable = false)
    private Date executedAt;

    @Column(name = "reason", nullable = false)
    private String reason;
}