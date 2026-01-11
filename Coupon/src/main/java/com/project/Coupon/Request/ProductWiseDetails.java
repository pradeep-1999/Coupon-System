package com.project.Coupon.Request;

import com.project.Coupon.Interfaces.CouponDetails;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@NoArgsConstructor
public class ProductWiseDetails implements CouponDetails{

	  private Long productId;
	  private Integer discount;
	
}
