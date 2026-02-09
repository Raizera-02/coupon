package com.couponapi.coupon.api.controller;

import javax.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.couponapi.coupon.api.dto.CouponResponseDto;
import com.couponapi.coupon.api.dto.CreateCouponRequestDto;
import com.couponapi.coupon.domain.Coupon;
import com.couponapi.coupon.service.CouponService;

@RestController
@RequestMapping("/coupon")
public class CouponController {

    private final CouponService service;

    public CouponController(CouponService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CouponResponseDto> create(
            @RequestBody @Valid CreateCouponRequestDto request) {

        Coupon coupon = service.create(request);
        return ResponseEntity.ok(CouponResponseDto.from(coupon));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CouponResponseDto> findById(@PathVariable String id) {

        Coupon coupon = service.findById(id);
        return ResponseEntity.ok(CouponResponseDto.from(coupon));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {

        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

