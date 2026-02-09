package com.couponapi.coupon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.couponapi.coupon.domain.Coupon;

public interface CouponRepository extends JpaRepository<Coupon, String> {

    boolean existsByCode(String code);
}

