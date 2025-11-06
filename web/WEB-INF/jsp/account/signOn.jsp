<%@ include file="../common/top.jsp"%>

<div id="Catalog">
    <%
        String registerMsg = (String)request.getAttribute("registerMsg");
        if(registerMsg != null){
            out.println("<font color='green'>" + registerMsg + "</font>");
        }
    %>

    <form action="signOn" method="post">
        <p>Please enter your username and password.</p>
        <c:if test="${requestScope.loginMsg != null}">
            <p><font color="red">${requestScope.loginMsg}</font></p>
        </c:if>

        <p>
            Username:<input type="text" name="username"><br />
            Password:<input type="text" name="password"><br />
            Code:<input type="text" name="loginCode"> ${sessionScope.code}
        </p>

        <input type="submit" value="Login" >
    </form>
    
    Need a user name and password?

    <a href="registerForm">Register Now!</a>

</div>

<%@ include file="../common/bottom.jsp"%>

