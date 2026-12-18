package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.dao.CategoryDao;

/** 管理员新增分类 */
@WebServlet("/CategoryAddServlet")
public class CategoryAddServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        String name = req.getParameter("cateName");
        if (name != null && !name.trim().isEmpty()) new CategoryDao().add(name.trim());
        resp.sendRedirect(req.getContextPath() + "/AdminServlet");
    }
}
