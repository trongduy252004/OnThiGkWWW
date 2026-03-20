<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Cập nhật Căn hộ</title></head>
<body>
<h2>Thay Đổi Thông Tin Căn Hộ</h2>

<form action="canho?action=update" method="post">
    <table cellpadding="5">
        <tr>
            <td>Mã Căn Hộ:</td>
            <td><input type="text" name="maCH" value="${canho.maCanHo}" readonly style="background-color: #eee;"></td>
        </tr>
        <tr>
            <td>Tên Căn Hộ:</td>
            <td><input type="text" name="tenCH" value="${canho.tenCanHo}" required></td>
        </tr>
        <tr>
            <td>Giá Thuê:</td>
            <td><input type="number" step="0.01" name="gia" value="${canho.giaThue}" required></td>
        </tr>
        <tr>
            <td>Diện Tích:</td>
            <td><input type="number" step="0.1" name="dt" value="${canho.dienTich}" required></td>
        </tr>
        <tr>
            <td>Hình Ảnh:</td>
            <td><input type="text" name="anh" value="${canho.hinhAnh}"></td>
        </tr>
        <tr>
            <td>Thuộc Tòa Nhà:</td>
            <td>
                <select name="maTN">
                    <c:forEach items="${listToaNha}" var="tn">
                        <option value="${tn.maToa}" ${tn.maToa == canho.maToa ? 'selected' : ''}>
                                ${tn.tenToa}
                        </option>
                    </c:forEach>
                </select>
            </td>
        </tr>
        <tr>
            <td colspan="2" style="text-align: center;">
                <button type="submit">Lưu Thay Đổi</button>
                <a href="canho?action=list"><button type="button">Hủy</button></a>
            </td>
        </tr>
    </table>
</form>
</body>
</html>