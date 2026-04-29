<%--
  Created by IntelliJ IDEA.
  User: huykan
  Date: 4/29/2026
  Time: 8:00 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<table border="1">
    <tr>
        <th>Mã</th><th>Diện tích</th><th>Trạng thái</th>
        <th>Tầng</th><th>Loại</th><th>Giá</th><th>Xóa</th>
    </tr>

    <c:forEach items="${list}" var="a">
        <tr>
            <td>${a.code}</td>
            <td>${a.area}</td>
            <td>${a.status}</td>
            <td>${a.floor}</td>
            <td>${a.type}</td>
            <td>${a.price}</td>
            <td>
                <a href="delete?id=${a.id}"
                   onclick="return confirm('Bạn có chắc chắn muốn xóa mặt bằng với mã số ${a.code}?')">
                    Xóa
                </a>
            </td>
        </tr>
    </c:forEach>

</table>
</body>
</html>
