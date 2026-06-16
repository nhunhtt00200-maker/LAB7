<%@page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login</title>
</head>
<body>
    <form action="${pageContext.request.contextPath}/user/login" method="post">
        <h2>Đăng nhập</h2>
        Username:
        <input name="username"><br>
        Password:
        <input type="password" name="password"><br>
        <button type="submit">Login</button>
    </form>
    <p style="color:red">${message}</p>
</body>
</html>