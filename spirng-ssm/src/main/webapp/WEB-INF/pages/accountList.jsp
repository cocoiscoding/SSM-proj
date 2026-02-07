<%--
  Created by IntelliJ IDEA.
  User: coocg
  Date: 2026/1/10
  Time: 9:21
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>list</title>
</head>
<body>
<h1>Account List</h1>
<table border="1">
  <tr>
    <th>id</th>
    <th>name</th>
    <th>money</th>
  </tr>
  <jsp:useBean id="accountList" scope="request" type="java.util.List"/>
  <c:forEach items="${accountList}" var="acc">
    <tr>
      <td>${acc.id}</td>
      <td>${acc.name}</td>
      <td>${acc.money}</td>
    </tr>
  </c:forEach>
</table>
</body>
</html>
