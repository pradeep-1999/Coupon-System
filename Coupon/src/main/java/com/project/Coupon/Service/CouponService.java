package com.project.Coupon.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.Coupon.Entities.Coupon;
import com.project.Coupon.Enums.CouponTypes;
import com.project.Coupon.ExceptionHandling.ResourceNotFoundException;
import com.project.Coupon.Interfaces.CouponDetails;
import com.project.Coupon.Repository.CouponRepository;
import com.project.Coupon.Request.BxGyDetails;
import com.project.Coupon.Request.CartRequest;
import com.project.Coupon.Request.CartWiseDetails;
import com.project.Coupon.Request.CouponRequest;
import com.project.Coupon.Request.Items;
import com.project.Coupon.Request.ProductQuantity;
import com.project.Coupon.Request.ProductWiseDetails;
import com.project.Coupon.Response.ApplicableCoupons;
import com.project.Coupon.Response.CartDiscountResponse;
import com.project.Coupon.Util.CouponRuleConverter;
import com.project.Coupon.Util.MapUtil;

@Service
public class CouponService {

//	@Autowired

	
	@Autowired
	CouponRepository couponRepo;
	
	private static Logger logger = LoggerFactory.getLogger(CouponService.class);
	
	public Coupon addCoupon(CouponRequest creq) {
		try {
	
			MapUtil mapUtil = new MapUtil();
			Coupon c = mapUtil.mapCouponRequestToEntity(creq);
			return couponRepo.save(c);
		}
		catch(Exception e) {
			logger.error(e.getMessage());
			return null;
		}
		
	}
	
	
	 public Coupon getCouponById(Long id) {
	        return couponRepo.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Coupon not found with id " + id));
	    }
	 
	 
	 public List<Coupon> getCoupons() {
	        return couponRepo.findAll();
	    }


/*	    public List<Coupon> getActiveCoupons() {
	        return repository.findActiveCoupons(LocalDateTime.now());
	    }   */

	 
	 // soft delete coupon 
	    public void disableCoupon(Long id) {
	        Coupon coupon = getCouponById(id);
	        coupon.setActive(false);
	        couponRepo.save(coupon);
	    }

	
	    public CartDiscountResponse calcDiscount(CartRequest cartRequest) {
	    	
	    	//MapUtil mapUtil = new MapUtil();
	    	CouponRuleConverter ruleConverter = new CouponRuleConverter();
	    	List<Coupon> couponList = couponRepo.findAll();
	    	List<Items> itemList = cartRequest.getCart().getItems();
	    	
	    	List<Coupon> cartWiseCouponList = couponList.stream().filter(c -> CouponTypes.CARTWISE.name().equals(c.getType()))
	    			.collect(Collectors.toList());
	    	
	    	List<Coupon> productWiseCouponList = couponList.stream().filter(c -> CouponTypes.PRODUCTWISE.name().equals(c.getType()))
	    			.collect(Collectors.toList());
	    	
	    	List<Coupon> bxgyWiseCouponList = couponList.stream().filter(c -> CouponTypes.BxGy.name().equals(c.getType()))
	    			.collect(Collectors.toList());
	    	
	    	
	    	List<ApplicableCoupons> applicableCouponsList = new ArrayList<>();
	    	
	    	
	    	int cartTotal = itemList.stream()
	    	        .mapToInt(item -> item.getPrice() * item.getQuantity())
	    	        .sum();
	    	
	    	
	    	// 1st case of applicablity Cart Wise Coupons
	    	for(Coupon c: cartWiseCouponList) {
	    		
	    		String couponDetailsJson = c.getCouponDetails();
	    		CouponDetails couponDetails = ruleConverter.convertToEntityAttribute(couponDetailsJson);
	    		
	    		if (!(couponDetails instanceof CartWiseDetails cartRule)) {
	    	       // throw new IllegalArgumentException("Not a cart-wise coupon");
	    			continue;
	    		}
	    	
	    		if (cartTotal < cartRule.getThreshold()) {
	    	        continue ; // not eligible
	    	    }

	    	    int discountAmount = (cartTotal * cartRule.getDiscount()) / 100;

	    	    ApplicableCoupons applicableCoupon = new ApplicableCoupons();
	    	    applicableCoupon.setCoupon_id(c.getId());
	    	    applicableCoupon.setDiscount(discountAmount);
	    	    applicableCoupon.setType(CouponTypes.CARTWISE.toString());
	    	     
	    	    applicableCouponsList.add(applicableCoupon); 		
	    	}
	    	
	    	// 2nd case of applicablity Product Wise Coupons

	    	for(Coupon c: productWiseCouponList) {
	    		String couponDetailsJson = c.getCouponDetails();
	    		CouponDetails couponDetails = ruleConverter.convertToEntityAttribute(couponDetailsJson);
	    		
	    		if (!(couponDetails instanceof ProductWiseDetails cartRule)) {
	    	       // throw new IllegalArgumentException("Not a Product-wise coupon");
	    			continue;
	    		}
	    	
	    		long targetProductId = cartRule.getProductId();
	    	
	    		 // Find product in cart
	    		Items item = itemList.stream()
	    	            .filter(i -> i.getProduct_id() == targetProductId)
	    	            .findFirst()
	    	            .orElse(null);
	    		
	    		 if (item == null) {
	    		        continue;
	    		    }
	    	
	    	  int productTotal = item.getPrice() * item.getQuantity();
	          int  discountAmount = (productTotal * cartRule.getDiscount()) / 100;  // assumming discount is always percentage

	       // Safety check
	          discountAmount = Math.min(discountAmount, productTotal);
	          
	            ApplicableCoupons applicableCoupon = new ApplicableCoupons();
	    	    applicableCoupon.setCoupon_id(c.getId());
	    	    applicableCoupon.setDiscount(discountAmount);
	    	    applicableCoupon.setType(CouponTypes.PRODUCTWISE.toString());
	    	     
	    	    applicableCouponsList.add(applicableCoupon); 	  
	    	  
	    }
	    
	    	
	    	// 3rd case of applicablity BXGY Wise Coupons

	    	for(Coupon c: bxgyWiseCouponList) {
	    	
	    		String couponDetailsJson = c.getCouponDetails();
	    		CouponDetails couponDetails = ruleConverter.convertToEntityAttribute(couponDetailsJson);
	    		
	    		
	    		if (!(couponDetails instanceof BxGyDetails rule)) {
	    	         continue; // not BXGY
	    	    }

	    	    // 1 Determine how many times coupon can be applied
	    	    int maxApplicable = Integer.MAX_VALUE;

	    	    for (ProductQuantity buy : rule.getBuyProducts()) {

	    	        int cartQty = itemList.stream()
	    	                .filter(i -> i.getProduct_id() == buy.getProductId())
	    	                .mapToInt(Items::getQuantity)
	    	                .sum();

	    	        int possible = cartQty / buy.getQuantity();
	    	        maxApplicable = Math.min(maxApplicable, possible);
	    	    }

	    	    maxApplicable = Math.min(maxApplicable, rule.getRepetitionLimit());

	    	    if (maxApplicable <= 0) continue;

	    	    //  Calculate discount (free items)
	    	    int discount = 0;

	    	    for (ProductQuantity free : rule.getGetProducts()) {

	    	        Items freeItem = itemList.stream()
	    	                .filter(i -> i.getProduct_id() == free.getProductId())
	    	                .findFirst()
	    	                .orElse(null);

	    	        if (freeItem == null) continue;

	    	        discount += freeItem.getPrice()
	    	                * free.getQuantity()
	    	                * maxApplicable;
	    	    }
	    	    ApplicableCoupons applicableCoupon = new ApplicableCoupons();
	    	    applicableCoupon.setCoupon_id(c.getId());
	    	    applicableCoupon.setDiscount(discount);
	    	    applicableCoupon.setType(CouponTypes.BxGy.toString());
	    	     
	    	    applicableCouponsList.add(applicableCoupon); 	   
	    	    
	    	}

	    	CartDiscountResponse cartDiscountResponse = new CartDiscountResponse();
	    	cartDiscountResponse.setApplicable_coupons(applicableCouponsList);
	    	
	    	return cartDiscountResponse;
	    	
	    }	
	
}
