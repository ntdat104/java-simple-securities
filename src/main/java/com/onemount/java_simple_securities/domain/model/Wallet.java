package com.onemount.java_simple_securities.domain.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
@Entity
@Table(name = "wallets", indexes = {
        @Index(columnList = "user_id"),
        @Index(columnList = "token_id"),
        @Index(columnList = "address")
})
public class Wallet extends AbstractModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "token_id", nullable = false)
    private String tokenId;

    @Column(name = "address", nullable = false)
    private String address = UUID.randomUUID().toString();

    @Column(name = "balance", nullable = false)
    private Double balance = 0.0;

    @Column(name = "locked_balance", nullable = false)
    private Double lockedBalance = 0.0;
}