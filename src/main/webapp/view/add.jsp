<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<form action="add" method="post" onsubmit="return validateForm()">

    Mã MB: <input name="code"><br>
    Diện tích: <input name="area"><br>

    Trạng thái:
    <select name="status">
        <option>Trống</option>
        <option>Hạ tầng</option>
        <option>Đầy đủ</option>
    </select><br>

    Tầng: <input name="floor"><br>

    Loại:
    <select name="type">
        <option>Văn phòng chia sẻ</option>
        <option>Văn phòng trọn gói</option>
    </select><br>

    Giá: <input name="price"><br>

    Ngày bắt đầu: <input name="startDate"><br>
    Ngày kết thúc: <input name="endDate"><br>

    <button>Lưu</button>
</form>

<script src="../assets/validate.js"></script>
</body>
</html>