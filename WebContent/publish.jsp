<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ page import="java.util.List,com.secondhand.bean.Category,com.secondhand.dao.CategoryDao" %>
<%
  request.setAttribute("categories", new CategoryDao().findAll());
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="title" value="发布物品 - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">
  <div class="content form-box">
    <h2>发布物品</h2>
    <c:if test="${not empty msg}"><div class="msg">${msg}</div></c:if>
    <c:choose>
      <c:when test="${sessionScope.user == null}">
        <div class="msg">请先<a href="<%=request.getContextPath()%>/login.jsp">登录</a>后再发布物品</div>
      </c:when>
      <c:otherwise>
        <form method="post" action="<%=request.getContextPath()%>/GoodsAddServlet" enctype="multipart/form-data">
          <div class="form-group"><label>物品名称 *</label><input type="text" name="name" required></div>
          <div class="form-group"><label>所属分类 *</label>
            <select name="cateId" required>
              <option value="">请选择分类</option>
              <c:forEach items="${categories}" var="c">
                <option value="${c.cateId}">${c.cateName}</option>
              </c:forEach>
            </select>
          </div>
          <div class="form-group"><label>描述</label><textarea name="description"></textarea></div>
          <div class="form-group"><label>价格（元）*</label><input type="number" step="0.01" name="price" required></div>
          <div class="form-group"><label>原价（元）</label><input type="number" step="0.01" name="oldPrice"></div>
          <div class="form-group"><label>成色</label>
            <select name="condition">
              <option>全新</option><option>九成新</option><option>八成新</option>
              <option>七成新</option><option>六成新及以下</option>
            </select>
          </div>
          <div class="form-group"><label>图片（jpg/png/gif，不超过2MB）</label><input type="file" name="image" accept="image/*"></div>
          <button class="btn" type="submit" style="width:100%">发布</button>
          <p style="color:#888;font-size:13px;margin-top:8px;text-align:center">发布后物品进入待审核状态，管理员审核通过后上架展示</p>
        </form>
      </c:otherwise>
    </c:choose>
  </div>
</div>
<%@ include file="footer.jsp" %>
