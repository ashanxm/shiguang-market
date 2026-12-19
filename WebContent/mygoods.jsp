<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="title" value="我发布的 - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">
  <div class="content">
    <h2>我发布的物品</h2>
    <c:if test="${not empty param.msg}"><div class="msg">${param.msg}</div></c:if>
    <c:choose>
      <c:when test="${empty goodsList}">
        <div class="empty">还没有发布物品，<a href="<%=request.getContextPath()%>/publish.jsp">去发布</a></div>
      </c:when>
      <c:otherwise>
        <table class="list">
          <tr><th>物品名称</th><th>分类</th><th>价格</th><th>状态</th><th>发布时间</th><th>操作</th></tr>
          <c:forEach items="${goodsList}" var="g">
            <tr>
              <td><a href="<%=request.getContextPath()%>/GoodsDetailServlet?goodsId=${g.goodsId}">${g.name}</a></td>
              <td>${g.cateName}</td>
              <td class="price">¥${g.price}</td>
              <td><span class="tag ${g.status == '在售' ? 'tag-ok' : 'tag-warn'}">${g.status}</span></td>
              <td>${g.pubTime}</td>
              <td>
                <a class="btn btn-sm btn-orange" href="<%=request.getContextPath()%>/edit.jsp?goodsId=${g.goodsId}">修改</a>
                <c:if test="${g.status == '在售'}">
                  <a class="btn btn-sm btn-gray" href="<%=request.getContextPath()%>/GoodsOffServlet?goodsId=${g.goodsId}">下架</a>
                </c:if>
              </td>
            </tr>
          </c:forEach>
        </table>
      </c:otherwise>
    </c:choose>
  </div>
</div>
<%@ include file="footer.jsp" %>
