<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>The SQL Gateway</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" />
  </head>
  <body>
    <main class="sql-gateway">
      <h1>The SQL Gateway</h1>
      <p class="description">Enter an SQL statement and click the Execute button.</p>

      <form action="${pageContext.request.contextPath}/sqlGateway" method="post">
        <label for="sqlStatement">SQL statement:</label>
        <textarea id="sqlStatement" name="sqlStatement" spellcheck="false" required><c:out value="${sqlStatement}" /></textarea>
        <button type="submit">Execute</button>
      </form>

      <section class="sql-result">
        <h2 id="result-heading">SQL result:</h2>
        <c:choose>
          <c:when test="${not empty sqlError}">
            <p class="result-message"><c:out value="${sqlError}"/></p>
          </c:when>

          <c:otherwise>
            <div class="result-content">${sqlResult}</div>
          </c:otherwise>
        </c:choose>
      </section>
    </main>
  </body>
</html>
