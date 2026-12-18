package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.bean.Goods;
import com.secondhand.dao.GoodsDao;
import com.secondhand.dao.FavoriteDao;
import com.secondhand.dao.MessageDao;
import com.secondhand.dao.OrderDao;

/** 商品详情：1页方案，基本信息+图片+发布人+留言+收藏+订单状态 */
@WebServlet("/GoodsDetailServlet")
public class GoodsDetailServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int goodsId = 0;
        try { goodsId = Integer.parseInt(req.getParameter("goodsId")); } catch (Exception e) {}
        GoodsDao goodsDao = new GoodsDao();
        Goods goods = goodsDao.findById(goodsId);
        if (goods == null) {
            req.setAttribute("msg", "该物品不存在或已删除");
            req.getRequestDispatcher("/error.jsp").forward(req, resp);
            return;
        }
        goodsDao.addViewCount(goodsId);   // 浏览量+1

        String sno = (String) req.getSession().getAttribute("sno");
        boolean favorited = sno != null && new FavoriteDao().exists(goodsId, sno);

        req.setAttribute("goods", goods);
        req.setAttribute("favorited", favorited);
        req.setAttribute("messages", new MessageDao().findByGoods(goodsId));
        req.setAttribute("orders", new OrderDao().findByGoods(goodsId));
        req.getRequestDispatcher("/detail.jsp").forward(req, resp);
    }
}
