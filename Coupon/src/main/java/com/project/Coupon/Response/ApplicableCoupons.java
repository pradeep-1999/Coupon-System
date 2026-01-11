package com.project.Coupon.Response;

import lombok.Data;

@Data
public class ApplicableCoupons {

	Long coupon_id;
	String type;
	Integer discount;
	
}
