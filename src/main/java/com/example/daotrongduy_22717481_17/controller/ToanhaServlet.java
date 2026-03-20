package com.example.daotrongduy_22717481_17.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ToanhaServlet extends HttpServlet {
    // Servlet này thầy tạo sẵn trong web.xml nhưng thực tế ta điều hướng mọi thứ
    // qua CanhoServlet cho dễ quản lý MVC. Bạn có thể để trống hoặc dùng để test.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("canho?action=list");
    }
}
