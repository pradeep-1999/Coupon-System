package com.project.Coupon.Entities;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.project.Coupon.Enums.CouponTypes;
import com.project.Coupon.Interfaces.CouponDetails;
import com.project.Coupon.Util.CouponRuleConverter;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "coupons",
       indexes = {
           @Index(name = "idx_coupons_active", columnList = "active"),
           @Index(name = "idx_coupons_type", columnList = "type"),
           @Index(name = "idx_coupons_validity", columnList = "validFrom, validTo"),
           @Index(name = "idx_rule_type", columnList = "ruleType"),
           @Index(name = "idx_rule_product_id", columnList = "ruleProductId")
       })
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

  //  @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private boolean active = true;

    private LocalDateTime validFrom;


    private LocalDateTime validTo;

    private Integer usageLimit;

    private Integer usedCount = 0;

    /** JSON rule column */
    @Column(columnDefinition = "json")
 //   @Convert(converter = CouponRuleConverter.class)
    private String couponDetails;

    /** Generated columns (read-only) */
    @Column(name = "rule_product_id", insertable = false, updatable = false)
    private Long ruleProductId;

    @Column(name = "rule_type", insertable = false, updatable = false)
    private String ruleType;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

}
