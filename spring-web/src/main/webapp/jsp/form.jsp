<%--
  Created by IntelliJ IDEA.
  User: coocg
  Date: 2026/1/5
  Time: 16:38
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/getparam4" method="post">
    <input type="text" name="userList[0].username"><br/>
    <input type="text" name="userList[0].age"><br/>

    <input type="text" name="userList[1].username"><br/>
    <input type="text" name="userList[1].age"><br/>

    <input type="text" name="userList[2].username"><br/>
    <input type="text" name="userList[2].age"><br/>
    <input type="submit" value="Submit">
</form>

</body>
</html>
