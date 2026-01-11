package com.project.Coupon.Util;

import com.project.Coupon.Interfaces.CouponDetails;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import tools.jackson.databind.ObjectMapper;

@Converter(autoApply = false)
public class CouponRuleConverter implements AttributeConverter<CouponDetails, String>    {


	private static final ObjectMapper objectMapper = new ObjectMapper();
	
	
	@Override
	public String convertToDatabaseColumn(CouponDetails couponDetails) {
		
		try {
			return objectMapper.writeValueAsString(couponDetails);
		} catch(Exception e) {
			throw new IllegalArgumentException("Unable to serialize coupon rule", e);	
		}
	}
	
	
		@Override
	    public CouponDetails convertToEntityAttribute(String dbData) {
	        try {
	            return objectMapper.readValue(dbData, CouponDetails.class);
	        } catch (Exception e) {
	            throw new IllegalArgumentException("Unable to deserialize coupon rule", e);
	        }
	    }
		
	}
	
