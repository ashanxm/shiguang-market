package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.bean.User;
import com.secondhand.dao.CategoryDao;
import com.secondhand.dao.GoodsDao;
import com.secondhand.dao.OrderDao;
import com.secondhand.dao.UserDao;

/** 后台管理：审核、分类维护、统计 */
@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null || !"管理员".equals(user.getRole())) {
            req.setAttribute("msg", "无权访问后台");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        }
        req.setAttribute("users", new UserDao().findAll());
        req.setAttribute("categories", new CategoryDao().findAll());
        req.setAttribute("hotGoods", new GoodsDao().findHot(10));
        req.setAttribute("pendingGoods", new GoodsDao().findByStatus("待审核"));
        req.setAttribute("totalDeal", new OrderDao().sumDealPrice());
        req.getRequestDispatcher("/admin.jsp").forward(req, resp);
    }
}
