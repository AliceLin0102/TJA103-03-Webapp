package com.order.controller;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.LinkedList;
import java.util.List;

import com.order.model.OrderService;
import com.order.model.OrderVO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class OrderServlet extends HttpServlet {
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		String action = req.getParameter("action");

		if ("getOne_For_Display".equals(action)) {
			List<String> errorMsgs = new LinkedList<String>();         
			req.setAttribute("errorMsgs", errorMsgs);

			/*************************** 1.接收請求參數 - 輸入格式的錯誤處理 **********************/

			String str = req.getParameter("orderId");
			if (str == null || (str.trim()).length() == 0) {
				errorMsgs.add("請輸入訂單編號");
			}
			if (!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req.getRequestDispatcher("/back_end/order/select_page.jsp");
				failureView.forward(req, res);
				return;
			}

			Integer orderId = null;
			try {                       
				orderId = Integer.valueOf(str);

			} catch (Exception e) {
				errorMsgs.add("訂單編號格式不正確");
			}
			if (!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req.getRequestDispatcher("/back_end/order/select_page.jsp");
				failureView.forward(req, res);
				return;
			}

			/*************************** 2.開始查詢資料 *****************************************/
			OrderService orderSvc = new OrderService();
			OrderVO orderVO = orderSvc.getOneOrder(orderId);
			if (orderVO == null) {
				errorMsgs.add("查無資料");
			}
			if (!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req.getRequestDispatcher("/back_end/order/select_page.jsp");
				failureView.forward(req, res);
				return;
			}
			/*************************** 3.查詢完成,準備轉交(Send the Success view) *************/
			req.setAttribute("orderVO", orderVO);
			String url = "/back_end/order/listOneOrder.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url);
			successView.forward(req, res);
		}
		if ("getOne_For_Update".equals(action)) {
			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);

			/*************************** 1.接收請求參數 ****************************************/
			Integer orderId = Integer.valueOf(req.getParameter("orderId"));

			/*************************** 2.開始查詢資料 ****************************************/
			OrderService orderSvc = new OrderService();
			OrderVO orderVO = orderSvc.getOneOrder(orderId);
			/*************************** 3.查詢完成,準備轉交(Send the Success view) ************/
			req.setAttribute("orderVO", orderVO);
			String url = "/back_end/order/update_order_input.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url);
			successView.forward(req, res);

		}
		if ("getByMember".equals(action)) {
		    List<String> errorMsgs = new LinkedList<String>();
		    req.setAttribute("errorMsgs", errorMsgs);

		    /*************************** 1.接收請求參數 ****************************************/
		    Integer memberId = Integer.valueOf(req.getParameter("memberId"));

		    /*************************** 2.開始查詢資料 ****************************************/
		    OrderService orderSvc = new OrderService();
		    List<OrderVO> list = orderSvc.findByMemberId(memberId); 

		    /*************************** 3.查詢完成,準備轉交(Send the Success view) ************/
		    HttpSession session = req.getSession();
		    session.setAttribute("listByMember", list); 
		    
		    req.setAttribute("list", list); 
		    String url = "/back_end/order/listByMember.jsp";
		    RequestDispatcher successView = req.getRequestDispatcher(url);
		    successView.forward(req, res);
		}

		
		if ("update".equals(action)) {
			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);

			/*************************** 1.接收請求參數 - 輸入格式的錯誤處理 **********************/
			Integer orderId = Integer.valueOf(req.getParameter("orderId").trim());
			Integer sessionId = Integer.valueOf(req.getParameter("sessionId"));
			Integer memberId = Integer.valueOf(req.getParameter("memberId"));
			Double totalPrice = Double.valueOf(req.getParameter("totalPrice"));
			Timestamp orderCreateTime = Timestamp.valueOf(req.getParameter("orderCreateTime"));

			Integer orderStatus = null;
			try {
				orderStatus = Integer.valueOf(req.getParameter("orderStatus").trim());
			} catch (NumberFormatException e) {
				orderStatus = 1;
				errorMsgs.add("請填1或2（1:訂單成功 2:訂單失敗）");
			}

			OrderVO orderVO = new OrderVO();
			orderVO.setOrderId(orderId);
			orderVO.setSessionId(sessionId);
			orderVO.setMemberId(memberId);
			orderVO.setTotalPrice(totalPrice);
			orderVO.setOrderStatus(orderStatus);
			orderVO.setOrderCreateTime(orderCreateTime);
			if (!errorMsgs.isEmpty()) {
				req.setAttribute("orderVO", orderVO);
				RequestDispatcher failureView = req.getRequestDispatcher("/back_end/order/update_order_input.jsp");
				failureView.forward(req, res);
			}

			/*************************** 2.開始查詢資料 ****************************************/
			OrderService orderSvc = new OrderService();
			orderVO = orderSvc.updateOrder(orderId, orderStatus);

			/*************************** 3.查詢完成,準備轉交(Send the Success view) ************/
			req.setAttribute("orderVO", orderVO);
			String url = "/back_end/order/listOneOrder.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url);
			successView.forward(req, res);

		}
		if ("insert".equals(action)) {
			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);

			/*********************** 1.接收請求參數 - 輸入格式的錯誤處理 *************************/
			Integer sessionId = null;
			try {
				sessionId = Integer.valueOf(req.getParameter("sessionId"));
			} catch (NumberFormatException e) {
				errorMsgs.add("請輸入場次編號");
			}
			Integer memberId = null;
			try {
				memberId = Integer.valueOf(req.getParameter("memberId"));
			} catch (NumberFormatException e) {
				errorMsgs.add("請輸入會員編號");
			}
			Double totalPrice = null;
			try {
				totalPrice = Double.valueOf(req.getParameter("totalPrice"));
			} catch (NumberFormatException e) {
				errorMsgs.add("請輸入訂單總金額");
			}
			Integer orderStatus = null;
			try {
				orderStatus = Integer.valueOf(req.getParameter("orderStatus"));
			} catch (NumberFormatException e) {
				errorMsgs.add("請輸入訂單狀態");
			}
			OrderVO orderVO=new OrderVO();
			orderVO.setSessionId(sessionId);
			orderVO.setMemberId(memberId);
			orderVO.setTotalPrice(totalPrice);
			orderVO.setOrderStatus(orderStatus);
			
			if(!errorMsgs.isEmpty()) {
				req.setAttribute("orderVO", orderVO);
				RequestDispatcher failureView=req.getRequestDispatcher("/back_end/order/addOrder.jsp");
				failureView.forward(req, res);
				return;
			}
			
			/***************************2.開始新增資料***************************************/
			OrderService orderSvc=new OrderService();
			orderVO=orderSvc.addOrder(sessionId, memberId, totalPrice, orderStatus);
			
			/***************************3.新增完成,準備轉交(Send the Success view)***********/
			String url="/back_end/order/listAllOrder.jsp";
			RequestDispatcher successView=req.getRequestDispatcher(url);
			successView.forward(req,res);
		}
		
	}

}
