<%@ include file="../common/top.jsp"%>
<%
    String msg = (String)request.getAttribute("msg");
    if(msg != null){
        out.println("<font color='red'>" + msg + "</font>");
    }
%>
<div id="Catalog">
    <form action="registerForm"  method="post">
        <h3>User Information</h3>

        <table>
            <tr>
                <td>User ID:</td>

                <td>
                    <input type="text" name="username">
                </td>
            </tr>
            <tr>
                <td>New password:</td>
                <td>
                    <input type="text" name="password">
                </td>
            </tr>
            <tr>
                <td>Repeat password:</td>
                <td>
                    <input type="text" name="repeatedPassword">
                </td>
            </tr>
            <tr>
                <td>code:</td>
                <td>
                    <input type="text" name="registerRightCode">
                </td>
                <td>
                    ${sessionScope.registerCode}
                </td>
            </tr>
        </table>

            <%@ include file="includeAccountField.jsp"%>

        <input type="submit" name="newAccount" value="Save Account Information" />

    </form>

</div>

<%@ include file="../common/bottom.jsp"%>