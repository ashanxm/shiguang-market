package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.bean.Goods;
import com.secondhand.dao.GoodsDao;

/** 修改商品信息（卖家改价、改描述） */
@WebServlet("/GoodsUpdateServlet")
public class GoodsUpdateServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        String sno = (String) req.getSession().getAttribute("sno");
        int goodsId = Integer.parseInt(req.getParameter("goodsId"));
        GoodsDao dao = new GoodsDao();
        Goods g = dao.findById(goodsId);
        if (g == null || sno == null || !g.getSeller().equals(sno)) {
            req.setAttribute("msg", "无权修改该物品");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        }
        g.setName(req.getParameter("name"));
        g.setCateId(Integer.parseInt(req.getParameter("cateId")));
        g.setDescription(req.getParameter("description"));
        g.setPrice(new java.math.BigDecimal(req.getParameter("price")));
        g.setCondition(req.getParameter("condition"));
        if (dao.update(g)) {
            resp.sendRedirect(req.getContextPath() + "/GoodsDetailServlet?goodsId=" + goodsId);
        } else {
            req.setAttribute("msg", "修改失败");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
        }
    }
}
