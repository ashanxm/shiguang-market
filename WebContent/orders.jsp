<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="title" value="我的订单 - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">
  <div class="content">
    <h2>我的订单</h2>
    <c:if test="${not empty msg}"><div class="msg">${msg}</div></c:if>
    <div style="margin-bottom:14px">
      <a class="btn btn-sm ${tab == 'buyer' ? '' : 'btn-gray'}" href="<%=request.getContextPath()%>/MyOrdersServlet?tab=buyer">我买的</a>
      <a class="btn btn-sm ${tab == 'seller' ? '' : 'btn-gray'}" href="<%=request.getContextPath()%>/MyOrdersServlet?tab=seller">我卖的</a>
    </div>
    <c:choose>
      <c:when test="${empty orders}"><div class="empty">暂无订单</div></c:when>
      <c:otherwise>
        <table class="list">
          <tr><th>订单号</th><th>物品</th><th>${tab == 'buyer' ? '卖家' : '买家'}</th><th>成交价</th><th>下单时间</th><th>状态</th><th>操作</th></tr>
          <c:forEach items="${orders}" var="o">
            <tr>
              <td>${o.orderId}</td>
              <td><a href="<%=request.getContextPath()%>/GoodsDetailServlet?goodsId=${o.goodsId}">${o.goodsName}</a></td>
              <td>${tab == 'buyer' ? o.seller : o.buyerName}</td>
              <td class="price">¥${o.dealPrice}</td>
              <td>${o.orderTime}</td>
              <td><span class="tag ${o.status == '已成交' ? 'tag-ok' : 'tag-warn'}">${o.status}</span></td>
              <td>
                <c:if test="${tab == 'seller' && o.status == '待确认'}">
                  <a class="btn btn-sm btn-green" href="<%=request.getContextPath()%>/OrderHandleServlet?action=confirm&orderId=${o.orderId}">确认</a>
                  <a class="btn btn-sm btn-gray" href="<%=request.getContextPath()%>/OrderHandleServlet?action=cancel&orderId=${o.orderId}">取消</a>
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
