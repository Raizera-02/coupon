package com.couponapi.coupon.domain.exception;

public class CouponAlreadyDeletedException extends RuntimeException {

    public CouponAlreadyDeletedException() {
        super("Coupon is already deleted");
    }
}
