package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.bean.Goods;
import com.secondhand.dao.GoodsDao;
import com.secondhand.dao.MessageDao;

/** 卖家回复留言 */
@WebServlet("/ReplyServlet")
public class ReplyServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        String sno = (String) req.getSession().getAttribute("sno");
        int msgId = Integer.parseInt(req.getParameter("msgId"));
        int goodsId = Integer.parseInt(req.getParameter("goodsId"));
        Goods g = new GoodsDao().findById(goodsId);
        if (g != null && sno != null && g.getSeller().equals(sno)) {
            new MessageDao().reply(msgId, req.getParameter("reply"));
        }
        resp.sendRedirect(req.getContextPath() + "/GoodsDetailServlet?goodsId=" + goodsId);
    }
}
