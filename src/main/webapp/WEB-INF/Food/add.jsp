<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>Thêm món ăn mới</title>
</head>
<body>

<h2>Thêm Món Ăn Mới</h2>

<%-- Hiển thị thông báo lỗi --%>
<c:if test="${not empty error}">
    <p style="color:red; font-weight:bold;">${error}</p>
</c:if>

<%-- Hiển thị thông báo thành công --%>
<c:if test="${not empty success}">
    <p style="color:green; font-weight:bold;">${success}</p>
    <p>Tổng số món trong hệ thống: <strong>${totalFoods}</strong></p>
</c:if>

<%--
    enctype="multipart/form-data" BẮT BUỘC khi form có upload file.
    Thiếu thuộc tính này, MultipartFile sẽ luôn rỗng.
--%>
<form action="/merchant/food/add" method="POST" enctype="multipart/form-data">

    <label>Tên món ăn:</label><br/>
    <input type="text" name="name" required/><br/><br/>

    <label>Danh mục:</label><br/>
    <select name="category">
        <c:forEach var="cat" items="${categories}">
            <option value="${cat}">${cat}</option>
        </c:forEach>
    </select><br/><br/>

    <label>Giá tiền (VNĐ):</label><br/>
    <input type="number" name="price" min="0" step="1000" required/><br/><br/>

    <label>Hình ảnh món ăn (.jpg, .jpeg, .png):</label><br/>
    <input type="file" name="image" accept="image/*" required/><br/><br/>

    <button type="submit">Thêm món</button>

</form>

</body>
</html>