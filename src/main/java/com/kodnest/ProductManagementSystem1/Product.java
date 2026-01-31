package com.kodnest.ProductManagementSystem1;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int pid;
	@Column
	String pname;
	@Column
	int price;
	@Column
	String des;
	@Column
	String category;
	@OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
	List<ProductImage>image;
	
	public Product() {
		
	}
	
	public Product(String pname, int price, String des, String category) {
		super();
		this.pname = pname;
		this.price = price;
		this.des = des;
		this.category = category;
	}

	public Product(String pname, int price, String des, String category, List<ProductImage> image) {
		super();
		
		this.pname = pname;
		this.price = price;
		this.des = des;
		this.category = category;
		this.image = image;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getDes() {
		return des;
	}

	public void setDes(String des) {
		this.des = des;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public List<ProductImage> getImage() {
		return image;
	}

	public void setImage(List<ProductImage> image) {
		this.image = image;
	}

	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pname=" + pname + ", price=" + price + ", des=" + des + ", category="
				+ category + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(category, des, pid, pname, price);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(category, other.category) && Objects.equals(des, other.des) && pid == other.pid
				&& Objects.equals(pname, other.pname) && price == other.price;
	}
	
	

	

	
	
	
	

}
