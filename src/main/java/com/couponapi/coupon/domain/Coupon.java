package com.couponapi.coupon.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.couponapi.coupon.domain.exception.CouponAlreadyDeletedException;
import com.couponapi.coupon.domain.exception.InvalidCouponCodeException;
import com.couponapi.coupon.domain.exception.InvalidDiscountValueException;
import com.couponapi.coupon.domain.exception.InvalidExpirationDateException;

@Entity
@Table(name = "coupons")
public class Coupon {
    
    @Id
    @Column(length = 36, nullable = false, updatable = false)
    private String id;

    @Column(nullable = false, length = 6, unique = true)
    private String code;

    @Column(nullable = false, length = 500)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal discountValue;

    @Column(nullable = false)
    private LocalDateTime expirationDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CouponStatus status;

    @Column(nullable = false)
    private boolean published;

    @Column(nullable = false)
    private boolean redeemed;

    protected Coupon() {}

    public Coupon(
            String code,
            String description,
            BigDecimal discountValue,
            LocalDateTime expirationDate,
            boolean published
    ) {
        this.id = UUID.randomUUID().toString();
        this.code = normalizeAndValidateCode(code);
        this.description = description;
        this.discountValue = validateDiscountValue(discountValue);
        this.expirationDate = validateExpirationDate(expirationDate);
        this.status = CouponStatus.ACTIVE;
        this.published = published;
        this.redeemed = false;
    }

    public void delete() {
        if (this.status == CouponStatus.DELETED) {
            throw new CouponAlreadyDeletedException();
        }
        this.status = CouponStatus.DELETED;
    }

    private String normalizeAndValidateCode(String rawCode) {
        if (rawCode == null) {
            throw new InvalidCouponCodeException("Coupon code cannot be null");
        }

        String normalized = rawCode.replaceAll("[^a-zA-Z0-9]", "");

        if (normalized.length() != 6) {
            throw new InvalidCouponCodeException("Coupon code must have exactly 6 alphanumeric characters");
        }

        return normalized;
    }

    private BigDecimal validateDiscountValue(BigDecimal discountValue) {
        if (discountValue == null) {
            throw new InvalidDiscountValueException("Discount value cannot be null");
        }

        if (discountValue.compareTo(BigDecimal.valueOf(0.5)) < 0) {
            throw new InvalidDiscountValueException("Discount value must be at least 0.5");
        }

        return discountValue;
    }

    private LocalDateTime validateExpirationDate(LocalDateTime expirationDate) {
        if (expirationDate == null) {
            throw new InvalidExpirationDateException("Expiration date cannot be null");
        }

        if (expirationDate.isBefore(LocalDateTime.now())) {
            throw new InvalidExpirationDateException("Expiration date cannot be in the past");
        }

        return expirationDate;
    }

    public String getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    public LocalDateTime getExpirationDate() {
        return expirationDate;
    }

    public CouponStatus getStatus() {
        return status;
    }

    public boolean isPublished() {
        return published;
    }

    public boolean isRedeemed() {
        return redeemed;
    }

}
