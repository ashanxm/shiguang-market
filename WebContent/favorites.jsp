<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="title" value="我的收藏 - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">
  <div class="content">
    <h2>我的收藏</h2>
    <c:choose>
      <c:when test="${empty favorites}"><div class="empty">还没有收藏任何物品</div></c:when>
      <c:otherwise>
        <table class="list">
          <tr><th>物品名称</th><th>收藏时间</th><th>操作</th></tr>
          <c:forEach items="${favorites}" var="f">
            <tr>
              <td><a href="<%=request.getContextPath()%>/GoodsDetailServlet?goodsId=${f.goodsId}">${f.goodsName}</a></td>
              <td>${f.favTime}</td>
              <td><a class="btn btn-sm btn-gray" href="<%=request.getContextPath()%>/FavoriteServlet?action=remove&goodsId=${f.goodsId}">取消收藏</a></td>
            </tr>
          </c:forEach>
        </table>
      </c:otherwise>
    </c:choose>
  </div>
</div>
<%@ include file="footer.jsp" %>
