package com.kodnest.ProductManagementSystem1;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table
public class ProductImage {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int image_id;
	@Column
	String imageurl;
	@ManyToOne
	@JoinColumn(name = "prodid")
	Product product;
	
	
	public ProductImage() {
		
	}


	public ProductImage(int image_id, String imageurl, Product product) {
		super();
		this.image_id = image_id;
		this.imageurl = imageurl;
		this.product = product;
	}

	public ProductImage(String imageurl) {
		super();
		this.imageurl = imageurl;
	}


	public int getImage_id() {
		return image_id;
	}


	public void setImage_id(int image_id) {
		this.image_id = image_id;
	}


	public String getImageurl() {
		return imageurl;
	}


	public void setImageurl(String image_url) {
		this.imageurl = image_url;
	}


	public Product getProduct() {
		return product;
	}


	public void setProduct(Product product) {
		this.product = product;
	}


	@Override
	public String toString() {
		return "ProductImage [image_id=" + image_id + ", imageurl=" + imageurl + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(image_id, imageurl);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ProductImage other = (ProductImage) obj;
		return image_id == other.image_id && Objects.equals(imageurl, other.imageurl);
	}
	
	
	
	

}
