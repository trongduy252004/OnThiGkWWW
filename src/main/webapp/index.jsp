<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // Khi người dùng vào trang chủ, lập tức đá sang Servlet để lấy danh sách
    response.sendRedirect("canho?action=list");
%>