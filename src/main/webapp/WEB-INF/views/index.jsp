<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Join our email list</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" />
  </head>
  <body>
    <main class="container">
      <h1>Join our email list</h1>
      <p class="description">To join our email list, enter your name and email address below.</p>
      <c:if test="${not empty message}">
        <p class="description"><i><c:out value="${message}" /></i></p>
      </c:if>

      <form action="${pageContext.request.contextPath}/emailList" method="post">
        <fieldset class="form-section">
          <div class="field-row">
            <label for="email">Email</label>
            <input
              type="email"
              id="email"
              name="email"
              value="<c:out value='${user.email}' />"
              required
            >
          </div>

          <div class="field-row">
            <label for="firstName">First Name</label>
            <input
              type="text"
              id="firstName"
              name="firstName"
              value="<c:out value='${user.firstName}' />"
              required
            >
          </div>

          <div class="field-row">
            <label for="lastName">Last Name</label>
            <input
              type="text"
              id="lastName"
              name="lastName"
              value="<c:out value='${user.lastName}' />"
              required
            >
          </div>
        </fieldset>
        <div class="action-row">
          <button type="submit" class="btn-submit">Join Now</button>
        </div>
      </form>
    </main>
  </body>
</html>
