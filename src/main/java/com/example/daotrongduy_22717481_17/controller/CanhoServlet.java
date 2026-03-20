package com.example.daotrongduy_22717481_17.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import com.example.daotrongduy_22717481_17.dao.*;
import com.example.daotrongduy_22717481_17.entities.Canho;
import java.io.IOException;
import java.util.List;

public class CanhoServlet extends HttpServlet {
    private CanhoDAO canhoDAO = new CanhoDAOImpl();
    private ToanhaDAO toanhaDAO = new ToanhaDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        // Luôn gửi danh sách tòa nhà sang view để làm thanh Lọc (Filter)
        request.setAttribute("listToaNha", toanhaDAO.getAll());

        switch (action) {
            case "list":
                request.setAttribute("listCH", canhoDAO.getAll());
                request.getRequestDispatcher("list.jsp").forward(request, response);
                break;
            case "detail":
                request.setAttribute("canho", canhoDAO.getById(request.getParameter("id")));
                request.getRequestDispatcher("detail.jsp").forward(request, response);
                break;
            case "search":
                String name = request.getParameter("txtSearch");
                request.setAttribute("listCH", canhoDAO.searchByName(name));
                request.getRequestDispatcher("list.jsp").forward(request, response);
                break;
            case "filter":
                String maToa = request.getParameter("maToa");
                request.setAttribute("listCH", canhoDAO.getByToaNha(maToa));
                request.getRequestDispatcher("list.jsp").forward(request, response);
                break;
            case "edit":
                request.setAttribute("canho", canhoDAO.getById(request.getParameter("id")));
                // Chuyển sang trang form cập nhật
                request.getRequestDispatcher("edit.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8"); // Sửa lỗi font tiếng Việt khi submit form
        String action = request.getParameter("action");

        if ("update".equals(action)) {
            String ma = request.getParameter("maCH");
            String ten = request.getParameter("tenCH");
            double gia = Double.parseDouble(request.getParameter("gia"));
            float dt = Float.parseFloat(request.getParameter("dt"));
            String anh = request.getParameter("anh");
            String maTN = request.getParameter("maTN");

            Canho ch = new Canho(ma, ten,anh, gia,maTN, dt );
            canhoDAO.update(ch);

            // Cập nhật xong thì quay về trang danh sách
            response.sendRedirect("canho?action=list");
        }
    }
}