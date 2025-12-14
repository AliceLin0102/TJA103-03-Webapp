<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.*"%>
<%@ page import="com.order.model.*"%>

<%
List<OrderVO> list = (List<OrderVO>) request.getAttribute("list");
if (list == null) {
	list = (List<OrderVO>) session.getAttribute("listByMember");
}

pageContext.setAttribute("list", list);
%>

<html>
<head>
<title>依會員查詢訂單 - listByMember.jsp</title>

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
	width: 800px;
	background-color: white;
	margin-top: 5px;
	margin-bottom: 5px;
}

table, th, td {
	border: 1px solid #CCCCFF;
}

th, td {
	padding: 5px;
	text-align: center;
}
</style>

</head>
<body bgcolor='white'>

	<table id="table-1">
		<tr>
			<td>
				<h3>依會員查詢訂單 - listByMember.jsp</h3>
				<h4>
					<a
						href="<%=request.getContextPath()%>/back_end/order/select_page.jsp"><img
						src="<%=request.getContextPath()%>/back_end/order/images/back1.gif"
						width="100" height="32" border="0">回首頁</a>
				</h4>
			</td>
		</tr>
	</table>

	<h3>會員編號：${list[0].memberId} 的所有訂單</h3>

	<table class="list">
		<tr>
			<th>會員編號</th>
			<th>訂單編號</th>
			<th>場次編號</th>
			<th>訂單總金額</th>
			<th>訂單狀態</th>
			<th>訂單建立時間</th>

		</tr>
		<%@ include file="page1.file"%>
		<c:forEach var="orderVO" items="${list}" begin="<%=pageIndex%>"
			end="<%=pageIndex+rowsPerPage-1%>">

			<tr>
				<td>${orderVO.memberId}</td>
				<td>${orderVO.orderId}</td>
				<td>${orderVO.sessionId}</td>
				<td>${orderVO.totalPrice}</td>
				<td>${orderVO.orderStatus}</td>
				<td>${orderVO.orderCreateTime}</td>
			</tr>
		</c:forEach>
	</table>
	<%@ include file="page2.file"%>

</body>
</html>