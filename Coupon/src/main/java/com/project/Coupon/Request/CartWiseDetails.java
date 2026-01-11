package com.project.Coupon.Request;

import com.project.Coupon.Interfaces.CouponDetails;

import lombok.Data;

@Data
public class CartWiseDetails implements CouponDetails{

	   private int threshold;
	    private int discount;		
	
}

