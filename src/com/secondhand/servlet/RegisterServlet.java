package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.bean.User;
import com.secondhand.dao.UserDao;

/** 注册处理 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        String sno = req.getParameter("sno");
        String name = req.getParameter("name");
        String password = req.getParameter("password");
        String phone = req.getParameter("phone");
        String college = req.getParameter("college");
        UserDao dao = new UserDao();
        if (dao.exists(sno)) {
            req.setAttribute("msg", "该学号已注册");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }
        User u = new User();
        u.setSno(sno); u.setName(name); u.setPassword(password);
        u.setPhone(phone); u.setCollege(college);
        if (dao.add(u)) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp?registered=1");
        } else {
            req.setAttribute("msg", "注册失败，请重试");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
        }
    }
}
