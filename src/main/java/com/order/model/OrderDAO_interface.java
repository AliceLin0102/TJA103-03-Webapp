package com.order.model;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

public interface OrderDAO_interface {
	public void insert(OrderVO orderVO);
	public void update(OrderVO orderVO);
	public OrderVO findByPrimaryKey(Integer orderId);
	public List<OrderVO> findByMemberId(Integer memberId);
	public List<Integer> getAllMemberId(); 
	public List<OrderVO> getAll();
}
