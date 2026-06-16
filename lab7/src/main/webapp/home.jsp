<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Page</title>
</head>
<body>
    <h1>TRANG ADMIN</h1>
    <p>Nếu bạn thấy trang này nghĩa là /admin/* đã chạy</p>
    <%
        Object user = session.getAttribute("user");
    %>
    <p>User đăng nhập: ${sessionScope.user.fullname}</p>
</body>
</html>