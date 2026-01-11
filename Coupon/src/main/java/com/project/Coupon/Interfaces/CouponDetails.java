package com.project.Coupon.Interfaces;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.project.Coupon.Request.BxGyDetails;
import com.project.Coupon.Request.CartWiseDetails;
import com.project.Coupon.Request.ProductWiseDetails;

@JsonTypeInfo(
	    use = JsonTypeInfo.Id.NAME,
	    include = JsonTypeInfo.As.PROPERTY,
	    property = "type"
	)
	@JsonSubTypes({
	    @JsonSubTypes.Type(value = CartWiseDetails.class, name = "CARTWISE"),
	    @JsonSubTypes.Type(value = ProductWiseDetails.class, name = "PRODUCTWISE"),
	    @JsonSubTypes.Type(value = BxGyDetails.class, name = "BxGy")
	})
public interface CouponDetails {

	
}
