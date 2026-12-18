package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.dao.OrderDao;

/** 下单处理：调用OrderDao.createOrder事务方法 */
@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String sno = (String) req.getSession().getAttribute("sno");
        if (sno == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        int goodsId = 0;
        try { goodsId = Integer.parseInt(req.getParameter("goodsId")); } catch (Exception e) {}

        if (new OrderDao().createOrder(goodsId, sno)) {
            resp.sendRedirect(req.getContextPath() + "/MyOrdersServlet");
        } else {
            req.setAttribute("msg", "下单失败：物品已成交、已下架，或不能购买自己的物品");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
        }
    }
}
