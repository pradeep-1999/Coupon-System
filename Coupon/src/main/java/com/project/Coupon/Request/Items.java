package com.project.Coupon.Request;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class Items {

    @JsonProperty("product_id")
	int product_id;
	int quantity;
	int price;
}
