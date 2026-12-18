package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.dao.OrderDao;

/** 卖家确认/取消订单 */
@WebServlet("/OrderHandleServlet")
public class OrderHandleServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String sno = (String) req.getSession().getAttribute("sno");
        if (sno == null) { resp.sendRedirect(req.getContextPath() + "/login.jsp"); return; }
        int orderId = Integer.parseInt(req.getParameter("orderId"));
        String action = req.getParameter("action");
        OrderDao dao = new OrderDao();
        boolean ok = "confirm".equals(action) ? dao.confirm(orderId, sno) : dao.cancel(orderId, sno);
        if (!ok) { req.setAttribute("msg", "操作失败，订单不存在或状态已变更"); }
        resp.sendRedirect(req.getContextPath() + "/MyOrdersServlet?tab=seller");
    }
}
