<%@ include file="../common/top.jsp"%>
<a href="mainForm">Return to Main Menu</a>

<link rel="stylesheet" href="css/listorder-style.css">
<div class="Catalog">

    <h2>My Orders</h2>

    <table>
        <tr>
            <th>Order ID</th>
            <th>Item ID</th>
            <th>Quantity</th>
            <th>Listprice</th>
            <th>Total Price</th>
            <th>Time</th>

        </tr>

        <c:forEach var="order" items="${sessionScope.orderList}">
            <tr>
                <td>${order.orderId}</td>
                <td>${order.itemid}</td>
                <td>${order.quantity}</td>
                <td>
                    <fmt:formatNumber value="${order.listprice}" pattern="$#,##0.00" />
                </td>
                <td>
                    <fmt:formatNumber value="${order.totalcost}" pattern="$#,##0.00" />
                </td>
                <td>
                    <fmt:formatDate value="${order.time}" pattern="yyyy/MM/dd hh:mm:ss" />
                </td>
            </tr>
        </c:forEach>
    </table>

</div>
<%@ include file="../common/bottom.jsp"%>



