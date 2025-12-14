package com.order.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


public class OrderVO implements Serializable{
	
	private Integer orderId;
	

	private Integer sessionId;
	

	private Integer memberId;
	

	private Double totalPrice;
	

	private Integer orderStatus;

	
	private Timestamp orderCreateTime;
	
	public OrderVO() {
		super();
	}

	public OrderVO(Integer orderId, Integer sessionId, Integer memberId, Double totalPrice, Integer orderStatus,
			Timestamp orderCreateTime) {
		super();
		this.orderId = orderId;
		this.sessionId = sessionId;
		this.memberId = memberId;
		this.totalPrice = totalPrice;
		this.orderStatus = orderStatus;
		this.orderCreateTime = orderCreateTime;
	}

	public Integer getOrderId() {
		return orderId;
	}

	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	public Integer getSessionId() {
		return sessionId;
	}

	public void setSessionId(Integer sessionId) {
		this.sessionId = sessionId;
	}

	public Integer getMemberId() {
		return memberId;
	}

	public void setMemberId(Integer memberId) {
		this.memberId = memberId;
	}

	public Double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public Integer getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(Integer orderStatus) {
		this.orderStatus = orderStatus;
	}

	public Timestamp getOrderCreateTime() {
		return orderCreateTime;
	}

	public void setOrderCreateTime(Timestamp orderCreateTime) {
		this.orderCreateTime = orderCreateTime;
	}
	
	
	
	
	
}	