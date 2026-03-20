<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Quản lý Căn hộ</title>
</head>
<body>
<h2>HỆ THỐNG QUẢN LÝ CĂN HỘ</h2>

<form action="canho" method="get">
    <input type="hidden" name="action" value="search">
    Nhập tên căn hộ: <input type="text" name="txtSearch">
    <button type="submit">Tìm kiếm</button>
</form>

<form action="canho" method="get">
    <input type="hidden" name="action" value="filter">
    Chọn tòa nhà:
    <select name="maToa">
        <c:forEach items="${listToaNha}" var="tn">
            <option value="${tn.maToa}">${tn.tenToa}</option>
        </c:forEach>
    </select>
    <button type="submit">Lọc</button>
    <a href="canho?action=list"><button type="button">Bỏ lọc</button></a>
</form>
<hr>

<table border="1" cellpadding="8" cellspacing="0">
    <tr style="background-color: #f2f2f2;">
        <th>Mã CH</th>
        <th>Tên Căn Hộ</th>
        <th>Giá Thuê (VND)</th>
        <th>Hành động</th>
    </tr>
    <c:forEach items="${listCH}" var="ch">
        <tr>
            <td>${ch.maCanHo}</td>
            <td>${ch.tenCanHo}</td>
            <td>${ch.giaThue}</td>
            <td>
                <a href="canho?action=detail&id=${ch.maCanHo}">Chi tiết</a> |
                <a href="canho?action=edit&id=${ch.maCanHo}">Sửa</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>