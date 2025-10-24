package com.onemount.java_simple_securities.domain.model;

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
@Table(name = "markets", indexes = {
        @Index(columnList = "base_token_id"),
        @Index(columnList = "quote_token_id"),
        @Index(columnList = "symbol")
})
public class Market extends AbstractModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "base_token_id", nullable = false)
    private Long baseTokenId;

    @Column(name = "quote_token_id", nullable = false)
    private Long quoteTokenId;

    @Column(name = "symbol", nullable = false, unique = true)
    private String symbol;

    @Column(name = "min_order_size", nullable = false)
    private Double minOrderSize;

    @Column(name = "price_precision", nullable = false)
    private Integer pricePrecision;
}