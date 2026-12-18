<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="title" value="${goods.name} - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">
  <div class="content">
    <c:if test="${not empty msg}"><div class="msg">${msg}</div></c:if>
    <p class="crumb"><a href="<%=request.getContextPath()%>/index.jsp">首页</a> &gt; ${goods.cateName} &gt; ${goods.name}</p>
    <div class="layout">
      <div>
        <c:choose>
          <c:when test="${not empty goods.image}">
            <img class="detail-photo" src="<%=request.getContextPath()%>/${goods.image}" alt="${goods.name}">
          </c:when>
          <c:otherwise>
            <img class="detail-photo" src="<%=request.getContextPath()%>/css/default.svg" alt="${goods.name}">
          </c:otherwise>
        </c:choose>
      </div>
      <div class="detail-info" style="flex:1">
        <h1>${goods.name}</h1>
        <div class="big-price">¥${goods.price}
          <c:if test="${not empty goods.oldPrice}"><span class="old-price" style="font-size:14px">原价 ¥${goods.oldPrice}</span></c:if>
        </div>
        <div class="meta">
          成色：${goods.condition}<br>
          分类：${goods.cateName}<br>
          发布时间：${goods.pubTime}<br>
          浏览量：${goods.viewCount}<br>
          状态：<span class="tag ${goods.status == '在售' ? 'tag-ok' : 'tag-warn'}">${goods.status}</span><br>
          发布人：${goods.sellerName}（${goods.seller}）
        </div>
        <p class="desc">${goods.description}</p>
        <div class="detail-actions">
          <c:choose>
            <c:when test="${sessionScope.sno == null}">
              <a class="btn" href="<%=request.getContextPath()%>/login.jsp">登录后收藏/下单</a>
            </c:when>
            <c:otherwise>
              <c:choose>
                <c:when test="${favorited}">
                  <a class="btn btn-gray" href="<%=request.getContextPath()%>/FavoriteServlet?action=remove&goodsId=${goods.goodsId}">取消收藏</a>
                </c:when>
                <c:otherwise>
                  <a class="btn" href="<%=request.getContextPath()%>/FavoriteServlet?action=add&goodsId=${goods.goodsId}">收藏</a>
                </c:otherwise>
              </c:choose>
              <c:if test="${goods.status == '在售' && sessionScope.sno != goods.seller}">
                <a class="btn btn-green" href="<%=request.getContextPath()%>/OrderServlet?goodsId=${goods.goodsId}">下单</a>
              </c:if>
              <c:if test="${sessionScope.sno == goods.seller && goods.status == '在售'}">
                <a class="btn btn-orange" href="<%=request.getContextPath()%>/edit.jsp?goodsId=${goods.goodsId}">修改</a>
                <a class="btn btn-gray" href="<%=request.getContextPath()%>/GoodsOffServlet?goodsId=${goods.goodsId}">下架</a>
              </c:if>
            </c:otherwise>
          </c:choose>
          <a class="btn btn-gray" href="<%=request.getContextPath()%>/index.jsp">返回</a>
        </div>
      </div>
    </div>

    <div class="sec">
      <h3>留言列表</h3>
      <c:forEach items="${messages}" var="m">
        <div class="msg-item">
          <span class="who">${m.userName}</span><span class="time">${m.msgTime}</span>
          <div>${m.content}</div>
          <c:if test="${not empty m.reply}">
            <div class="reply">卖家回复：${m.reply}</div>
          </c:if>
        </div>
      </c:forEach>
      <c:if test="${empty messages}"><p style="color:#999">暂无留言</p></c:if>
      <c:if test="${sessionScope.user != null}">
        <form method="post" action="<%=request.getContextPath()%>/MessageServlet" style="margin-top:12px">
          <input type="hidden" name="goodsId" value="${goods.goodsId}">
          <input type="text" name="content" class="msg-input" placeholder="说点什么..." required>
          <button class="btn btn-sm" type="submit">留言</button>
        </form>
      </c:if>
    </div>

    <div class="sec">
      <h3>订单信息</h3>
      <c:forEach items="${orders}" var="o">
        <div class="msg-item">
          买家 ${o.buyerName} · 成交价 ¥${o.dealPrice} · ${o.orderTime} ·
          <span class="tag ${o.status == '已成交' ? 'tag-ok' : 'tag-warn'}">${o.status}</span>
        </div>
      </c:forEach>
      <c:if test="${empty orders}"><p style="color:#999">暂无订单</p></c:if>
    </div>
  </div>
</div>
<%@ include file="footer.jsp" %>
