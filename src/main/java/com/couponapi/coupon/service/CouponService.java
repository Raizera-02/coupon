package com.couponapi.coupon.service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.couponapi.coupon.api.dto.CreateCouponRequestDto;
import com.couponapi.coupon.domain.Coupon;
import com.couponapi.coupon.repository.CouponRepository;

@Service
@Transactional
public class CouponService {

    private final CouponRepository repository;

    public CouponService(CouponRepository repository) {
        this.repository = repository;
    }

    public Coupon create(CreateCouponRequestDto request) {

        Coupon coupon = new Coupon(
            request.getCode(),
            request.getDescription(),
            request.getDiscountValue(),
            request.getExpirationDate(),
            Boolean.TRUE.equals(request.getPublished())
        );

        if (repository.existsByCode(coupon.getCode())) {
            throw new IllegalStateException("Coupon code already exists");
        }

        return repository.save(coupon);
    }

    public Coupon findById(String id) {
        return repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Coupon not found"));
    }

    public void delete(String id) {
        Coupon coupon = findById(id);
        coupon.delete();
        repository.save(coupon);
    }
}

