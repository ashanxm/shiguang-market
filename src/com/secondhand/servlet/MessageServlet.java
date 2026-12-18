package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.dao.MessageDao;

/** 发表留言 */
@WebServlet("/MessageServlet")
public class MessageServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        String sno = (String) req.getSession().getAttribute("sno");
        if (sno == null) { resp.sendRedirect(req.getContextPath() + "/login.jsp"); return; }
        int goodsId = Integer.parseInt(req.getParameter("goodsId"));
        String content = req.getParameter("content");
        if (content != null && !content.trim().isEmpty()) {
            new MessageDao().add(goodsId, sno, content.trim());
        }
        resp.sendRedirect(req.getContextPath() + "/GoodsDetailServlet?goodsId=" + goodsId);
    }
}
