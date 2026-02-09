package com.couponapi.coupon.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.couponapi.coupon.api.dto.CreateCouponRequestDto;
import com.couponapi.coupon.domain.Coupon;
import com.couponapi.coupon.domain.CouponStatus;
import com.couponapi.coupon.domain.exception.CouponAlreadyDeletedException;
import com.couponapi.coupon.repository.CouponRepository;

@SpringBootTest
@Transactional
class CouponServiceTest {

    @Autowired
    private CouponService service;

    @Autowired
    private CouponRepository repository;

@Test
void shouldCreateCouponSuccessfully() {

    Coupon coupon = service.create(validRequest());

    assertNotNull(coupon.getId());
    assertEquals("ABC123", coupon.getCode());
    assertEquals(CouponStatus.ACTIVE, coupon.getStatus());
    assertFalse(coupon.isRedeemed());

    assertTrue(repository.findById(coupon.getId()).isPresent());
}

@Test
void shouldNotAllowDuplicateCouponCode() {

    CreateCouponRequestDto request = validRequest();

    service.create(request);

    assertThrows(IllegalStateException.class, () -> {
        service.create(request);
    });
}

@Test
void shouldFindCouponById() {

    Coupon created = service.create(validRequest());

    Coupon found = service.findById(created.getId());

    assertEquals(created.getId(), found.getId());
}

@Test
void shouldThrowExceptionWhenCouponNotFound() {

    assertThrows(EntityNotFoundException.class, () -> {
        service.findById("non-existing-id");
    });
}

@Test
void shouldSoftDeleteCoupon() {

    Coupon coupon = service.create(validRequest());

    service.delete(coupon.getId());

    Coupon deleted = service.findById(coupon.getId());

    assertEquals(CouponStatus.DELETED, deleted.getStatus());
}

@Test
void shouldNotAllowDeletingCouponTwice() {

    Coupon coupon = service.create(validRequest());

    service.delete(coupon.getId());

    assertThrows(CouponAlreadyDeletedException.class, () -> {
        service.delete(coupon.getId());
    });
}


private CreateCouponRequestDto validRequest() {
    CreateCouponRequestDto request = new CreateCouponRequestDto();

    request.setCode("ABC-123");
    request.setDescription("Valid description");
    request.setDiscountValue(BigDecimal.valueOf(1.0));
    request.setExpirationDate(LocalDateTime.now().plusDays(1));
    request.setPublished(false);

    return request;
}



}
