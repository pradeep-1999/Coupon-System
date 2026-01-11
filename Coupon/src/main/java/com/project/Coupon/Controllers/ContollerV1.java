package com.project.Coupon.Controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.Coupon.Entities.Coupon;
import com.project.Coupon.Request.CartRequest;
import com.project.Coupon.Request.CouponRequest;
import com.project.Coupon.Response.CartDiscountResponse;
import com.project.Coupon.Service.CouponService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ContollerV1 {

	@Autowired
	CouponService couponService;
	
	private static Logger logger = LoggerFactory.getLogger(CouponService.class);


	 @GetMapping("/getAll")
	    public ResponseEntity<?> getCoupons() {
	        List<Coupon> responseList = couponService.getCoupons();
	        return ResponseEntity.ok(responseList);
	    }
	 
	
	 @GetMapping("/{id}")
	    public ResponseEntity<?> getCouponById(@PathVariable Long id) {
	        Coupon response = couponService.getCouponById(id);
	        return ResponseEntity.ok(response);
	    }
	
	
	@PostMapping("/addCoupon")
	ResponseEntity<?> saveCoupon(@Valid @RequestBody CouponRequest couponReq){
		
		Coupon coupon = couponService.addCoupon(couponReq);

		if(coupon !=null)
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(coupon);
		
		
		else
			return ResponseEntity
	                .status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(coupon);
				
	}
	
	@DeleteMapping("/deleteCoupon/{id}")
	ResponseEntity<?> deleteCoupon(@PathVariable Long id){

		try{
		couponService.disableCoupon(id);
		return ResponseEntity.ok("Coupon deleted ");
		}catch(Exception e) {
			return (ResponseEntity<?>) ResponseEntity.internalServerError();
		}
	}
		
		
	@GetMapping("/applyCoupons")
	ResponseEntity<?> applyCoupon(@RequestBody CartRequest cartRequest){

		try {
			
			CartDiscountResponse cartDiscountResponse = couponService.calcDiscount(cartRequest);
			   return ResponseEntity
		                .status(HttpStatus.OK)
		                .body(cartDiscountResponse);
				
		}catch(Exception e) {
			logger.error(e.getLocalizedMessage());
			return (ResponseEntity<?>) ResponseEntity.internalServerError();	
		}
		
	
  }

}