package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import com.secondhand.bean.Goods;
import com.secondhand.dao.GoodsDao;
import com.secondhand.dao.CategoryDao;
import com.secondhand.util.Page;

/** 首页：在售商品名录，支持分类与关键词检索、分页 */
@WebServlet("/GoodsListServlet")
public class GoodsListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String keyword = req.getParameter("keyword");
        if (keyword == null) keyword = "";
        int cateId = 0;
        try { cateId = Integer.parseInt(req.getParameter("cateId")); } catch (Exception e) {}
        java.math.BigDecimal minPrice = null;
        java.math.BigDecimal maxPrice = null;
        try { String s = req.getParameter("minPrice"); if (s != null && !s.trim().isEmpty()) minPrice = new java.math.BigDecimal(s); } catch (Exception e) {}
        try { String s = req.getParameter("maxPrice"); if (s != null && !s.trim().isEmpty()) maxPrice = new java.math.BigDecimal(s); } catch (Exception e) {}

        int current = 1;
        try { current = Integer.parseInt(req.getParameter("page")); } catch (Exception e) {}

        GoodsDao dao = new GoodsDao();
        int total = dao.count(keyword, cateId, minPrice, maxPrice);
        Page page = new Page(current, 8, total);
        List<Goods> goodsList = dao.findByPage(keyword, cateId, minPrice, maxPrice, page);

        req.setAttribute("goodsList", goodsList);
        req.setAttribute("page", page);
        req.setAttribute("keyword", keyword);
        req.setAttribute("cateId", cateId);
        req.setAttribute("minPrice", minPrice);
        req.setAttribute("maxPrice", maxPrice);
        req.setAttribute("categories", new CategoryDao().findAll());
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}
