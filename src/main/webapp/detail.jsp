<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Chi tiết căn hộ</title></head>
<body>
<h2>Chi Tiết Căn Hộ: ${canho.tenCanHo}</h2>
<ul>
    <li><b>Mã căn hộ:</b> ${canho.maCanHo}</li>
    <li><b>Giá thuê:</b> ${canho.giaThue} VND</li>
    <li><b>Diện tích:</b> ${canho.dienTich} m2</li>
    <li><b>Hình ảnh:</b> ${canho.hinhAnh}</li>
    <li><b>Thuộc Tòa nhà (Mã):</b> ${canho.maToa}</li>
</ul>
<a href="canho?action=list">Quay lại danh sách</a>
</body>
</html>