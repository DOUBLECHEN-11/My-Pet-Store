<%@ include file="../common/top.jsp"%>
<%
    String msg = (String)request.getAttribute("msg");
    if(msg != null){
        out.println("<font color='red'>" + msg + "</font>");
    }
%>
<div id="Catalog">
    <form action="updateAccountForm"  method="post">
        <h2>Update Account</h2>
        <h3>User Information</h3>

        <table>
            <tr>
                <td>User ID:</td>

                <td>
                    ${sessionScope.loginAccount.username}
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
                    <input type="text" name="updateRightCode">
                </td>
                <td>
                    ${sessionScope.updateCode}
                </td>
            </tr>
        </table>

        <h3>Account Information</h3>

        <table>
            <tr>
                <td>First name:</td>
                <td>
                    <input type="text" name="account.firstName"  value="${sessionScope.loginAccount.firstName}">
                </td>
            </tr>
            <tr>
                <td>Last name:</td>
                <td> <input type="text" name="account.lastName"  value="${sessionScope.loginAccount.lastName}"></td>
            </tr>
            <tr>
                <td>Email:</td>
                <td> <input type="text" name="account.email" size="40"  value="${sessionScope.loginAccount.email}"></td>
            </tr>
            <tr>
                <td>Phone:</td>
                <td><input type="text" name="account.phone" value="${sessionScope.loginAccount.phone}"></td>
            </tr>
            <tr>
                <td>Address 1:</td>
                <td> <input type="text" name="account.address1" size="40" value="${sessionScope.loginAccount.address1}"></td>
            </tr>
            <tr>
                <td>Address 2:</td>
                <td><input type="text" name="account.address2" size="40" value="${sessionScope.loginAccount.address2}"></td>
            </tr>
            <tr>
                <td>City:</td>
                <td>  <input type="text" name="account.city" value="${sessionScope.loginAccount.city}"></td>
            </tr>
            <tr>
                <td>State:</td>
                <td><input type="text" name="account.state" size="4" value="${sessionScope.loginAccount.state}"></td>
            </tr>
            <tr>
                <td>Zip:</td>
                <td>  <input type="text" name="account.zip" size="10" value="${sessionScope.loginAccount.zip}"></td>
            </tr>
            <tr>
                <td>Country:</td>
                <td>  <input type="text" name="account.country" size="15" value="${sessionScope.loginAccount.country}"></td>
            </tr>
        </table>


        <h3>Profile Information</h3>

        <table>
            <tr>
                <td>Language Preference:</td>
                <td>
                    <select name="account.languagePreference" >
                        <c:forEach var="language" items="${sessionScope.languages}">
                            <option value="${language.languageId}">${language.languages}</option>
                        </c:forEach>
                    </select>

                </td>
            </tr>
            <tr>
                <td>Favourite Category:</td>
                <td>
                    <select name="account.favouriteCategoryId">
                        <c:forEach var="category" items="${sessionScope.categories}">
                            <option value="${category.categoryId}">${category.name}</option>
                        </c:forEach>
                    </select>
                </td>
            </tr>
            <tr>
                <td>Enable MyList</td>
                <td><input type="checkbox" name="account.listOption" value="1"/></td>
            </tr>
            <tr>
                <td>Enable MyBanner</td>
                <td><input type="checkbox" name="account.bannerOption" value="1"/></td>
            </tr>

        </table>

        <input type="submit" name="newAccount" value="update Account" />

    </form>


</div>

<%@ include file="../common/bottom.jsp"%>