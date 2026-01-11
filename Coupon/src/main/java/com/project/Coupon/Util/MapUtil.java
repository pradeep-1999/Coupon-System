package com.project.Coupon.Util;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;

import com.project.Coupon.Entities.Coupon;
import com.project.Coupon.Enums.CouponTypes;
import com.project.Coupon.Interfaces.CouponDetails;
import com.project.Coupon.Request.BxGyDetails;
import com.project.Coupon.Request.CouponRequest;

import tools.jackson.databind.ObjectMapper;

public class MapUtil {

	@Autowired
	CouponRuleConverter ruleConverter;
	
	public Coupon mapCouponRequestToEntity(CouponRequest coupopnRequest) {
		
	      Coupon coupon = new Coupon();
	      
	      CouponTypes type = coupopnRequest.getType();  
	      CouponDetails details = coupopnRequest.getCouponDetails();
	      coupon.setType(type.toString());
	      ObjectMapper mapper = new ObjectMapper();

	      String detailsJson = mapper.writeValueAsString(details);
	      coupon.setCouponDetails(detailsJson);
	    	  
	         // Extract repetition limit if applicable 
	     if (details instanceof BxGyDetails bxgyDetails) {
	         coupon.setUsageLimit(bxgyDetails.getRepetitionLimit());
	          } else {
	              coupon.setUsageLimit(null);
	          }
	          coupon.setCreatedAt(LocalDateTime.now());
	          coupon.setUpdatedAt(LocalDateTime.now());
	
	          return coupon;
	}
	
}
