package com.secondhand.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.secondhand.bean.User;
import com.secondhand.dao.GoodsDao;

/** 管理员审核物品：审核通过/驳回新发布，上架/下架在售物品 */
@WebServlet("/AdminAuditServlet")
public class AdminAuditServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        if (user == null || !"管理员".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp"); return;
        }
        int goodsId = Integer.parseInt(req.getParameter("goodsId"));
        String action = req.getParameter("action");
        String status;
        if ("audit".equals(action) || "on".equals(action)) status = "在售";   // 审核通过 / 恢复上架
        else status = "下架";                                                  // 驳回 / 下架
        new GoodsDao().changeStatus(goodsId, status);
        resp.sendRedirect(req.getContextPath() + "/AdminServlet");
    }
}
