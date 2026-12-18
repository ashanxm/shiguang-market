<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="com.secondhand.bean.Goods,com.secondhand.dao.GoodsDao,com.secondhand.dao.CategoryDao" %>
<%
  String sno=(String)session.getAttribute("sno");
  int id=0; try{id=Integer.parseInt(request.getParameter("goodsId"));}catch(Exception e){}
  Goods g=new GoodsDao().findById(id);
  if(sno==null || g==null || !g.getSeller().equals(sno)){
%>
  <div class="msg">无权修改该物品</div>
<% } else { %>
<c:set var="title" value="修改物品 - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">
  <div class="content form-box">
    <h2>修改物品信息</h2>
    <form method="post" action="<%=request.getContextPath()%>/GoodsUpdateServlet">
      <input type="hidden" name="goodsId" value="${param.goodsId}">
      <div class="form-group"><label>物品名称</label><input type="text" name="name" value="<%=g.getName()%>" required></div>
      <div class="form-group"><label>所属分类</label>
        <select name="cateId">
          <% for(com.secondhand.bean.Category c:new CategoryDao().findAll()){ %>
          <option value="<%=c.getCateId()%>" <%=c.getCateId()==g.getCateId()?"selected":""%>><%=c.getCateName()%></option>
          <% } %>
        </select>
      </div>
      <div class="form-group"><label>描述</label><textarea name="description"><%=g.getDescription()==null?"":g.getDescription()%></textarea></div>
      <div class="form-group"><label>价格（元）</label><input type="number" step="0.01" name="price" value="<%=g.getPrice()%>" required></div>
      <div class="form-group"><label>成色</label><input type="text" name="condition" value="<%=g.getCondition()%>"></div>
      <button class="btn" type="submit" style="width:100%">保存修改</button>
    </form>
  </div>
</div>
<%@ include file="footer.jsp" %>
<% } %>
