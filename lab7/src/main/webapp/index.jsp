<%@page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home</title>
</head>
<body>

    <h2>Visitors: ${applicationScope.visitors}</h2>

    <c:choose>
        <c:when test="${empty sessionScope.user}">
            Welcome you
        </c:when>

        <c:otherwise>
            Welcome ${sessionScope.user.fullname},

            <a href="${pageContext.request.contextPath}/logout">
                Đăng xuất
            </a>

            <c:if test="${sessionScope.user.admin == true}">
                <a href="${pageContext.request.contextPath}/home.jsp">
                    Quản trị
                </a>
            </c:if>

        </c:otherwise>
    </c:choose>

</body>
</html>