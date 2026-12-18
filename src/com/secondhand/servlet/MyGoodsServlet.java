package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.dao.GoodsDao;

/** 我发布的物品 */
@WebServlet("/MyGoodsServlet")
public class MyGoodsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String sno = (String) req.getSession().getAttribute("sno");
        if (sno == null) { resp.sendRedirect(req.getContextPath() + "/login.jsp"); return; }
        req.setAttribute("goodsList", new GoodsDao().findBySeller(sno));
        req.getRequestDispatcher("/mygoods.jsp").forward(req, resp);
    }
}
