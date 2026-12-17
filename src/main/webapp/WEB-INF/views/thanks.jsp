<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>EmailList JDBC</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" />
  </head>
  <body>
    <main class="container">
      <h1>Thanks for joining our email list!</h1>
      <p class="description">Here is the information that you entered:</p>
      <c:if test="${not empty errorMessage}">
        <p style="color: red;">${errorMessage}</p>
      </c:if>

      <section class="thanks-form-section">
        <section class="field-row">
          <label>Email:</label>
          <span><c:out value="${user.email}"/></span>
        </section>

        <section class="field-row">
          <label>First Name:</label>
          <span><c:out value="${user.firstName}"/></span>
        </section>

        <section class="field-row">
          <label>Last Name:</label>
          <span><c:out value="${user.lastName}"/></span>
        </section>
      </section>

      <form action="${pageContext.request.contextPath}/emailList" method="get">
        <section class="action-row">
          <button type="submit" class="btn-submit">Return</button>
        </section>
      </form>
    </main>
  </body>
</html>
