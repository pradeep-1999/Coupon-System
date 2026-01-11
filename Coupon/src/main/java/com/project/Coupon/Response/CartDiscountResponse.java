package com.project.Coupon.Response;

import java.util.List;

import lombok.Data;

@Data
public class CartDiscountResponse {

	List<ApplicableCoupons> applicable_coupons;
	
	
}
