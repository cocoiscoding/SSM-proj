<%--
  Created by IntelliJ IDEA.
  User: coocg
  Date: 2026/1/10
  Time: 10:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Save</title>
</head>
<body>
<h1>Save account</h1>
<form name="accountForm" action="${pageContext.request.contextPath}/account/save" method="post">
  Account name: <input type="text" name="name"><br>
  Money: <input type="text" name="money"><br>
  <input type="submit" value="Submit">
</form>
</body>
</html>
