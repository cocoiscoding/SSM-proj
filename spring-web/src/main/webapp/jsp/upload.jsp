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
<%--<form action="${pageContext.request.contextPath}/uploadFile" method="post" enctype="multipart/form-data">--%>
<form action="${pageContext.request.contextPath}/uploadMultiFile" method="post" enctype="multipart/form-data">
    名称：<input type="text" name="username"/>
    上传文件1：<input type="file" name="uploadFiles"/>
    上传文件2：<input type="file" name="uploadFiles"/>
    上传文件3：<input type="file" name="uploadFiles"/>
    点击上传：<input type="submit" value="提交">
</form>

</body>
</html>
