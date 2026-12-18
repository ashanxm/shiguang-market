package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.bean.User;
import com.secondhand.dao.UserDao;

/** 管理员删除用户 */
@WebServlet("/UserDeleteServlet")
public class UserDeleteServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null || !"管理员".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp"); return;
        }
        String sno = req.getParameter("sno");
        if (sno != null && !"admin".equals(sno)) new UserDao().delete(sno);
        resp.sendRedirect(req.getContextPath() + "/AdminServlet");
    }
}
