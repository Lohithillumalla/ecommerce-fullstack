package com.service;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="ProductData")
public class Products {
	@Id
	@column(name="Product_Name")
	private String productName;
	private double productPrice;
	private String productBrand;
	private String productReview;
	private String productCategory;
	private int productExpiryDate;
	
	public Products()
	{
		
	}
	public Products(String productName, double productPrice, String productBrand, String productReview,
			String productCategory, int productExpiryDate) {
		super();
		this.productName = productName;
		this.productPrice = productPrice;
		this.productBrand = productBrand;
		this.productReview = productReview;
		this.productCategory = productCategory;
		this.productExpiryDate = productExpiryDate;
	}
	@Override
	public String toString() {
		return "Products [productName=" + productName + ", productPrice=" + productPrice + ", productBrand="
				+ productBrand + ", productReview=" + productReview + ", productCategory=" + productCategory
				+ ", productExpiryDate=" + productExpiryDate + "]";
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}
	public String getProductBrand() {
		return productBrand;
	}
	public void setProductBrand(String productBrand) {
		this.productBrand = productBrand;
	}
	public String getProductReview() {
		return productReview;
	}
	public void setProductReview(String productReview) {
		this.productReview = productReview;
	}
	public String getProductCategory() {
		return productCategory;
	}
	public void setProductCategory(String productCategory) {
		this.productCategory = productCategory;
	}
	public int getProductExpiryDate() {
		return productExpiryDate;
	}
	public void setProductExpiryDate(int productExpiryDate) {
		this.productExpiryDate = productExpiryDate;
	}
	

}
