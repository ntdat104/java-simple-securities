package com.onemount.java_simple_securities.domain.model;

import com.onemount.java_simple_securities.application.enums.FuturesContractTypeEnum;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
@Entity
@Table(name = "futures_contracts", indexes = {
        @Index(columnList = "market_id"),
        @Index(columnList = "type")
})
public class FuturesContract extends AbstractModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "market_id", nullable = false)
    private Long marketId;

    @Column(name = "type", nullable = false)
    private FuturesContractTypeEnum type;

    @Column(name = "funding_rate", nullable = false)
    private Double fundingRate;

    @Column(name = "next_funding_time", nullable = false)
    private Date nextFundingTime;

    @Column(name = "maintenance_margin_rate", nullable = false)
    private Double maintenanceMarginRate;
}