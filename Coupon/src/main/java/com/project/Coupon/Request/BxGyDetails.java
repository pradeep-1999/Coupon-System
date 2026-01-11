package com.project.Coupon.Request;

import java.util.List;

import com.project.Coupon.Interfaces.CouponDetails;

import lombok.Data;

@Data
public class BxGyDetails implements CouponDetails{
    
	private List<ProductQuantity> buyProducts;
    private List<ProductQuantity> getProducts;
    private int repetitionLimit;
  
}
