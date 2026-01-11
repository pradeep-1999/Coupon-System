package com.project.Coupon.Request;

import com.project.Coupon.Enums.CouponTypes;
import com.project.Coupon.Interfaces.CouponDetails;

import lombok.Data;

@Data
public class CouponRequest {

	private CouponTypes type;
	
	private CouponDetails couponDetails;
	
}
