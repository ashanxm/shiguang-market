package com.secondhand.servlet;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import com.secondhand.bean.Goods;
import com.secondhand.dao.GoodsDao;
import com.secondhand.util.UploadUtil;

/** 发布商品：支持图片上传 */
@MultipartConfig
@WebServlet("/GoodsAddServlet")
public class GoodsAddServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        String seller = (String) req.getSession().getAttribute("sno");
        if (seller == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        Goods g = new Goods();
        g.setName(req.getParameter("name"));
        try { g.setCateId(Integer.parseInt(req.getParameter("cateId"))); } catch (Exception e) {}
        g.setDescription(req.getParameter("description"));
        try { g.setPrice(new BigDecimal(req.getParameter("price"))); } catch (Exception e) {}
        try {
            String old = req.getParameter("oldPrice");
            if (old != null && !old.trim().isEmpty()) g.setOldPrice(new BigDecimal(old));
        } catch (Exception e) {}
        g.setCondition(req.getParameter("condition"));
        g.setSeller(seller);

        // 图片上传
        try {
            Part part = req.getPart("image");
            String fileName = UploadUtil.checkAndName(part);
            if (!fileName.isEmpty()) {
                String dir = getServletContext().getRealPath("/upload");
                new File(dir).mkdirs();
                part.write(dir + File.separator + fileName);
                g.setImage("upload/" + fileName);
            }
        } catch (IllegalArgumentException ex) {
            req.setAttribute("msg", ex.getMessage());
            req.getRequestDispatcher("/publish.jsp").forward(req, resp);
            return;
        }

        if (new GoodsDao().add(g)) {
            resp.sendRedirect(req.getContextPath() + "/mygoods.jsp?msg=" + java.net.URLEncoder.encode("发布成功，物品进入待审核状态，管理员审核通过后上架", "utf-8"));
        } else {
            req.setAttribute("msg", "发布失败，请重试");
            req.getRequestDispatcher("/publish.jsp").forward(req, resp);
        }
    }
}
