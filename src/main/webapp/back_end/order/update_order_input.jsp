<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="com.order.model.*"%>

<%
OrderVO orderVO = (OrderVO) request.getAttribute("orderVO");
%>

<html>
<head>
<meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1" />
<title>訂單資料修改 - update_order_input.jsp</title>

<style>
table#table-1 {
	background-color: #CCCCFF;
	border: 2px solid black;
	text-align: center;
}

table#table-1 h4 {
	color: red;
	display: block;
	margin-bottom: 1px;
}

h4 {
	color: blue;
	display: inline;
}
</style>

<style>
table {
	width: 450px;
	background-color: white;
	margin-top: 1px;
	margin-bottom: 1px;
}

table, th, td {
	border: 0px solid #CCCCFF;
}

th, td {
	padding: 1px;
}
</style>

</head>
<body bgcolor='white'>

	<table id="table-1">
		<tr>
			<td>
				<h3>訂單資料修改 - update_order_input.jsp</h3>
				<h4>
					<a href="<%=request.getContextPath()%>/back_end/order/select_page.jsp">
					<img src="<%=request.getContextPath()%>/back_end/order/images/back1.gif" width="100" height="32" border="0">回首頁</a>
				</h4>
			</td>
		</tr>
	</table>

	<h3>資料修改:</h3>

	<%-- 錯誤表列 --%>
	<c:if test="${not empty errorMsgs}">
		<font style="color: red">請修正以下錯誤:</font>
		<ul>
			<c:forEach var="message" items="${errorMsgs}">
				<li style="color: red">${message}</li>
			</c:forEach>
		</ul>
	</c:if>

	<FORM METHOD="post" ACTION="<%=request.getContextPath()%>/order/order.do" name="form1">
		<table>
			<tr>
				<td>訂單編號:<font color=red><b>*</b></font></td>
				<td>${orderVO.orderId}<input type="hidden" name="orderId"
					value="${orderVO.orderId}">
				</td>
			</tr>
			<tr>
				<td>場次編號:</td>
				<td>${orderVO.sessionId}<input type="hidden" name="sessionId"
					value="${orderVO.sessionId}">
				</td>
			</tr>
			<tr>
				<td>會員編號:</td>
				<td>${orderVO.memberId}<input type="hidden" name="memberId"
					value="${orderVO.memberId}">
				</td>
			</tr>
			<tr>
				<td>訂單總金額:</td>
				<td>${orderVO.totalPrice}<input type="hidden" name="totalPrice"
					value="${orderVO.totalPrice}">
				</td>
			</tr>
			<tr>
				<td>訂單建立時間:</td>
				<td>${orderVO.orderCreateTime}<input type="hidden"
					name="orderCreateTime" value="${orderVO.orderCreateTime}">
				</td>
			</tr>
			<tr>
				<td>訂單狀態:<font color=red><b>*</b></font></td>
				<td><input type="TEXT" name="orderStatus"
					value="${orderVO.orderStatus}" size="10" /> （1:付款成功 2:付款失敗）</td>
			</tr>
		</table>
		<br> 
		<input type="hidden" name="action" value="update"> 
		<input type="submit" value="送出修改">
	</FORM>
</body>
</html>