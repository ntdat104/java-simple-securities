package com.onemount.java_simple_securities.domain.model;

import com.onemount.java_simple_securities.application.enums.KycStatusEnums;
import com.onemount.java_simple_securities.application.enums.StatusEnums;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
@Entity
@Table(name = "users", indexes = {
        @Index(columnList = "email"),
        @Index(columnList = "phone_number")
})
public class User extends AbstractModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "email", nullable = false, unique = true, length = 50)
    private String email;

    @Column(name = "phone_number", nullable = false, unique = true, length = 20)
    private String phoneNumber;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "kyc_status", nullable = false)
    private KycStatusEnums kycStatus = KycStatusEnums.UN_VERIFY;

    @Column(name = "two_fa_enabled")
    private Boolean twoFaEnabled = false;

    @Column(name = "status", nullable = false)
    private StatusEnums status = StatusEnums.ACTIVE;
}