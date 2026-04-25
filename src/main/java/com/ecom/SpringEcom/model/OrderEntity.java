package com.ecom.SpringEcom.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne
	private Product product;
	private int quanity;
	private BigDecimal totalPrice;
	
	@ManyToOne(fetch= FetchType.LAZY)
	private Orders order;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public int getQuanity() {
		return quanity;
	}

	public void setQuanity(int quanity) {
		this.quanity = quanity;
	}

	public BigDecimal getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(BigDecimal totalPrice) {
		this.totalPrice = totalPrice;
	}

	public Orders getOrder() {
		return order;
	}

	public void setOrder(Orders order) {
		this.order = order;
	}

	public OrderEntity(int id, Product product, int quanity, BigDecimal totalPrice, Orders order) {
		super();
		this.id = id;
		this.product = product;
		this.quanity = quanity;
		this.totalPrice = totalPrice;
		this.order = order;
	}
	
	

	public OrderEntity(Product product, int quanity, BigDecimal totalPrice, Orders order) {
		super();
		this.product = product;
		this.quanity = quanity;
		this.totalPrice = totalPrice;
		this.order = order;
	}

	public OrderEntity() {
		super();
	}

	@Override
	public String toString() {
		return "OrderEntity [id=" + id + ", product=" + product + ", quanity=" + quanity + ", totalPrice=" + totalPrice
				+ ", order=" + order + "]";
	}
	
	
}
