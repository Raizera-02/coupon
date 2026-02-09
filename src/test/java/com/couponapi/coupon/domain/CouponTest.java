package com.couponapi.coupon.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import com.couponapi.coupon.domain.exception.CouponAlreadyDeletedException;
import com.couponapi.coupon.domain.exception.InvalidCouponCodeException;
import com.couponapi.coupon.domain.exception.InvalidDiscountValueException;
import com.couponapi.coupon.domain.exception.InvalidExpirationDateException;

public class CouponTest {
    @Test
    void shouldCreateCouponWithValidData() {
        Coupon coupon = new Coupon(
                "ABC-123",
                "Valid coupon",
                BigDecimal.valueOf(0.8),
                LocalDateTime.now().plusDays(1),
                false
        );

        assertNotNull(coupon.getId());
        assertEquals("ABC123", coupon.getCode());
        assertEquals(CouponStatus.ACTIVE, coupon.getStatus());
        assertFalse(coupon.isRedeemed());
        assertFalse(coupon.isPublished());
    }

    @Test
    void shouldNotCreateCouponWhenCodeIsNull() {
        InvalidCouponCodeException exception = assertThrows(
                InvalidCouponCodeException.class,
                () -> new Coupon(
                        null,
                        "Invalid coupon",
                        BigDecimal.valueOf(1.0),
                        LocalDateTime.now().plusDays(1),
                        true
                )
        );

        assertEquals("Coupon code cannot be null", exception.getMessage());
    }

    @Test
    void shouldNotCreateCouponWhenCodeAfterNormalizationIsNotSixCharacters() {
        InvalidCouponCodeException exception = assertThrows(
                InvalidCouponCodeException.class,
                () -> new Coupon(
                        "AB-1",
                        "Invalid coupon",
                        BigDecimal.valueOf(1.0),
                        LocalDateTime.now().plusDays(1),
                        true
                )
        );

        assertEquals(
                "Coupon code must have exactly 6 alphanumeric characters",
                exception.getMessage()
        );
    }

    @Test
    void shouldNotCreateCouponWhenDiscountIsLessThanMinimum() {
        InvalidDiscountValueException exception = assertThrows(
                InvalidDiscountValueException.class,
                () -> new Coupon(
                        "ABC123",
                        "Invalid discount",
                        BigDecimal.valueOf(0.4),
                        LocalDateTime.now().plusDays(1),
                        false
                )
        );

        assertEquals(
                "Discount value must be at least 0.5",
                exception.getMessage()
        );
    }

    @Test
    void shouldNotCreateCouponWhenDiscountIsNull() {
        InvalidDiscountValueException exception = assertThrows(
                InvalidDiscountValueException.class,
                () -> new Coupon(
                        "ABC123",
                        "Null discount",
                        null,
                        LocalDateTime.now().plusDays(1),
                        false
                )
        );

        assertEquals(
                "Discount value cannot be null",
                exception.getMessage()
        );
    }

    @Test
    void shouldNotCreateCouponWhenExpirationDateIsInThePast() {
        InvalidExpirationDateException exception = assertThrows(
                InvalidExpirationDateException.class,
                () -> new Coupon(
                        "ABC123",
                        "Expired coupon",
                        BigDecimal.valueOf(1.0),
                        LocalDateTime.now().minusDays(1),
                        false
                )
        );

        assertEquals(
                "Expiration date cannot be in the past",
                exception.getMessage()
        );
    }

    @Test
    void shouldDeleteCouponSuccessfully() {
        Coupon coupon = new Coupon(
                "ABC123",
                "Coupon to delete",
                BigDecimal.valueOf(1.0),
                LocalDateTime.now().plusDays(1),
                false
        );

        coupon.delete();

        assertEquals(CouponStatus.DELETED, coupon.getStatus());
    }

    @Test
    void shouldNotDeleteCouponTwice() {
        Coupon coupon = new Coupon(
                "ABC123",
                "Coupon to delete",
                BigDecimal.valueOf(1.0),
                LocalDateTime.now().plusDays(1),
                false
        );

        coupon.delete();

        CouponAlreadyDeletedException exception = assertThrows(
                CouponAlreadyDeletedException.class,
                coupon::delete
        );

        assertEquals("Coupon is already deleted", exception.getMessage());
    }
}
