<%--
  Created by IntelliJ IDEA.
  User: coocg
  Date: 2026/1/6
  Time: 9:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/uploadFile" method="post" enctype="multipart/form-data">
  名称：<input type="text" name="username"/>
  上传文件：<input type="file" name="uploadFile"/>
  点击上传：<input type="submit" value="提交">
</form>

</body>
</html>
