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
@Table(name = "tokens", indexes = {
        @Index(columnList = "symbol"),
        @Index(columnList = "network"),
        @Index(columnList = "contract_address")
})
public class Token extends AbstractModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "symbol", nullable = false, unique = true)
    private String symbol;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "network", nullable = false, length = 50)
    private String network;

    @Column(name = "contract_address", nullable = false)
    private String contractAddress;

    @Column(name = "decimals", nullable = false)
    private Integer decimals;
}