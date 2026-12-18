package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.dao.FavoriteDao;

/** 收藏/取消收藏（通过action参数区分） */
@WebServlet("/FavoriteServlet")
public class FavoriteServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String sno = (String) req.getSession().getAttribute("sno");
        if (sno == null) { resp.sendRedirect(req.getContextPath() + "/login.jsp"); return; }
        int goodsId = Integer.parseInt(req.getParameter("goodsId"));
        String action = req.getParameter("action");
        FavoriteDao dao = new FavoriteDao();
        if ("remove".equals(action)) dao.remove(goodsId, sno);
        else dao.add(goodsId, sno);
        resp.sendRedirect(req.getContextPath() + "/GoodsDetailServlet?goodsId=" + goodsId);
    }
}
