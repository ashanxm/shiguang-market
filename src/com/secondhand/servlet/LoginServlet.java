package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.secondhand.bean.User;
import com.secondhand.dao.UserDao;

/** 登录处理 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        String sno = req.getParameter("sno");
        String password = req.getParameter("password");
        UserDao dao = new UserDao();
        User user = dao.login(sno, password);
        if (user == null) {
            req.setAttribute("msg", "学号或密码错误");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }
        HttpSession session = req.getSession();
        session.setAttribute("user", user);
        session.setAttribute("sno", user.getSno());
        resp.sendRedirect(req.getContextPath() + "/index.jsp");
    }
}
