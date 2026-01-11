package com.project.Coupon.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Product")
public class Product {

	@Id
	private Long id;

	private String name;
	
	private String category;   // Buy Category Or Get Category

	
}
