package com.project.Coupon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.Coupon.Entities.Coupon;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, Long> {

}
