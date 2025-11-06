<%@ include file="../common/top.jsp"%>

<div id="BackLink">
    <a href="mainForm">Return to Main Menu</a>
</div>

<div id="Catalog">
    <table>
        <tr>
            <th>&nbsp;Product  description</th>
            <th>Product ID</th>
            <th>Name</th>
        </tr>
        <c:forEach var="product" items="${sessionScope.productList}">
            <tr>
                <td>
                        ${product.description}
                </td>
                <td>
                    <b> <a href="productForm?productId=${product.productId}">${product.productId}</a>
                    </b>
                </td>
                <td>${product.name}</td>
            </tr>
        </c:forEach>

    </table>

</div>

<%@ include file="../common/bottom.jsp"%>




