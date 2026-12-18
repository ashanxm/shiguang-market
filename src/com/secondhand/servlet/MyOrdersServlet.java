package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.dao.OrderDao;

/** 我的订单：买家/卖家两个视角 */
@WebServlet("/MyOrdersServlet")
public class MyOrdersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String sno = (String) req.getSession().getAttribute("sno");
        if (sno == null) { resp.sendRedirect(req.getContextPath() + "/login.jsp"); return; }
        String tab = req.getParameter("tab");
        OrderDao dao = new OrderDao();
        if ("seller".equals(tab)) {
            req.setAttribute("orders", dao.findBySeller(sno));
        } else {
            req.setAttribute("orders", dao.findByBuyer(sno));
        }
        req.setAttribute("tab", tab == null ? "buyer" : tab);
        req.getRequestDispatcher("/orders.jsp").forward(req, resp);
    }
}
