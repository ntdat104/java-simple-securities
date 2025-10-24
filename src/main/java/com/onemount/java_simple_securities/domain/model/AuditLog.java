package com.onemount.java_simple_securities.domain.model;

import com.onemount.java_simple_securities.application.enums.ActionEnum;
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
@Table(name = "audit_logs", indexes = {
        @Index(columnList = "user_id"),
        @Index(columnList = "device")
})
public class AuditLog extends AbstractModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "action", nullable = false)
    private ActionEnum action;

    @Column(name = "ip_address", nullable = false)
    private String ipAddress;

    @Column(name = "device", nullable = false)
    private String device;

    @Column(name = "timestamp", nullable = false)
    private Date timestamp;
}