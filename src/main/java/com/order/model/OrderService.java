package com.order.model;

import java.sql.Timestamp;
import java.util.List;

public class OrderService {
	private OrderDAO_interface dao;

	public OrderService() {
		dao = new OrderJDBCDAO();
	}

	public OrderVO addOrder(Integer sessionId, Integer memberId, Double totalPrice, Integer orderStatus) {
		OrderVO orderVO = new OrderVO();

		orderVO.setSessionId(sessionId);
		orderVO.setMemberId(memberId);
		orderVO.setTotalPrice(totalPrice);
		orderVO.setOrderStatus(orderStatus);
		dao.insert(orderVO);

		return orderVO;
	}

	public OrderVO updateOrder(Integer orderId, Integer orderStatus) {
		OrderVO orderVO = new OrderVO();
		orderVO.setOrderId(orderId);
		orderVO.setOrderStatus(orderStatus);
		dao.update(orderVO);

		return dao.findByPrimaryKey(orderId);
	}

	public OrderVO getOneOrder(Integer orderId) {
		return dao.findByPrimaryKey(orderId);
	}

	public List<OrderVO> findByMemberId(Integer memberId) {
		return dao.findByMemberId(memberId);
	}

	public List<Integer> getAllMemberId() {
		return dao.getAllMemberId();
	}

	public List<OrderVO> getAll() {
		return dao.getAll();
	}

}
