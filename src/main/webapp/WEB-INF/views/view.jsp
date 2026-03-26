<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 26/03/2026
  Time: 4:50 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
  <form method="post">
      <input type="text" name="number1" required>
      <input type="text" name="number2" required>
      <input type="submit" name="operator" value="+">
      <input type="submit" name="operator" value="-">
      <input type="submit" name="operator" value="*">
      <input type="submit" name="operator" value="/">

  </form>
<p>${message}</p>
<c:remove var="message"/>
<h1>${result}</h1>

</body>
</html>
