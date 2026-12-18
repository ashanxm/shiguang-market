package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.dao.FavoriteDao;

/** 我的收藏列表 */
@WebServlet("/MyFavoriteServlet")
public class MyFavoriteServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String sno = (String) req.getSession().getAttribute("sno");
        if (sno == null) { resp.sendRedirect(req.getContextPath() + "/login.jsp"); return; }
        req.setAttribute("favorites", new FavoriteDao().findBySno(sno));
        req.getRequestDispatcher("/favorites.jsp").forward(req, resp);
    }
}
