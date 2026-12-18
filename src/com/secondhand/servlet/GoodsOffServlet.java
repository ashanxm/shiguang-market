package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.bean.Goods;
import com.secondhand.dao.GoodsDao;

/** 下架商品 */
@WebServlet("/GoodsOffServlet")
public class GoodsOffServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String sno = (String) req.getSession().getAttribute("sno");
        int goodsId = Integer.parseInt(req.getParameter("goodsId"));
        GoodsDao dao = new GoodsDao();
        Goods g = dao.findById(goodsId);
        if (g != null && sno != null && g.getSeller().equals(sno)) {
            dao.offShelf(goodsId);
        }
        resp.sendRedirect(req.getContextPath() + "/MyGoodsServlet");
    }
}
