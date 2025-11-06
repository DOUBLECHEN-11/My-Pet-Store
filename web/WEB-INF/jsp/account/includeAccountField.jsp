<h3>Account Information</h3>

<table>
  <tr>
    <td>First name:</td>
    <td>
      <input type="text" name="account.firstName">
    </td>
  </tr>
  <tr>
    <td>Last name:</td>
    <td> <input type="text" name="account.lastName"></td>
  </tr>
  <tr>
    <td>Email:</td>
    <td> <input type="text" name="account.email" size="40"></td>
  </tr>
  <tr>
    <td>Phone:</td>
    <td><input type="text" name="account.phone"></td>
  </tr>
  <tr>
    <td>Address 1:</td>
    <td> <input type="text" name="account.address1" size="40"></td>
  </tr>
  <tr>
    <td>Address 2:</td>
    <td><input type="text" name="account.address2" size="40"></td>
  </tr>
  <tr>
    <td>City:</td>
    <td>  <input type="text" name="account.city"></td>
  </tr>
  <tr>
    <td>State:</td>
    <td><input type="text" name="account.state" size="4"></td>
  </tr>
  <tr>
    <td>Zip:</td>
    <td>  <input type="text" name="account.zip" size="10"></td>
  </tr>
  <tr>
    <td>Country:</td>
    <td>  <input type="text" name="account.country" size="15"></td>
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
