<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
  request.setCharacterEncoding("utf-8");
  String ctx = request.getContextPath();
  String uri = request.getRequestURI();
  String cur = uri.substring(uri.lastIndexOf('/') + 1);
  // 根据当前请求计算导航高亮
  String navHome = "", navPub = "", navOrder = "", navFav = "", navGoods = "", navAdmin = "", navLogin = "", navReg = "";
  if (cur.equals("index.jsp") || cur.equals("GoodsListServlet") || cur.equals("GoodsDetailServlet") || cur.equals("detail.jsp")) navHome = " class=\"active\"";
  else if (cur.equals("publish.jsp")) navPub = " class=\"active\"";
  else if (cur.startsWith("MyOrders") || cur.startsWith("OrderServlet")) navOrder = " class=\"active\"";
  else if (cur.startsWith("MyFavorite") || cur.startsWith("FavoriteServlet")) navFav = " class=\"active\"";
  else if (cur.startsWith("MyGoods") || cur.equals("edit.jsp") || cur.startsWith("GoodsOff")) navGoods = " class=\"active\"";
  else if (cur.startsWith("Admin")) navAdmin = " class=\"active\"";
  else if (cur.equals("login.jsp")) navLogin = " class=\"active\"";
  else if (cur.equals("register.jsp")) navReg = " class=\"active\"";
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>${title != null ? title : '拾光集市'}</title>
<link rel="stylesheet" href="<%=ctx%>/css/style.css">
</head>
<body>
<div class="topbar">
  <div class="wrap">
    <a class="logo" href="<%=ctx%>/index.jsp">
      <svg class="logo-icon" viewBox="0 0 48 48" aria-hidden="true">
        <defs>
          <linearGradient id="logoBg" x1="0" y1="0" x2="1" y2="1">
            <stop offset="0" stop-color="#FFB35C"/><stop offset="1" stop-color="#EE8F39"/>
          </linearGradient>
        </defs>
        <rect x="2" y="2" width="44" height="44" rx="14" fill="url(#logoBg)"/>
        <path d="M15 19h18l-1.6 19.2a2.4 2.4 0 0 1-2.4 2.2H19a2.4 2.4 0 0 1-2.4-2.2L15 19z" fill="none" stroke="#fff" stroke-width="2.6" stroke-linejoin="round"/>
        <path d="M19.5 19a4.5 4.5 0 0 1 9 0" fill="none" stroke="#fff" stroke-width="2.6" stroke-linecap="round"/>
      </svg>
      拾光集市
      <span class="logo-sub">校园二手交易平台</span>
    </a>
    <div class="nav">
      <a href="<%=ctx%>/index.jsp" <%=navHome%>>首页</a>
      <a href="<%=ctx%>/publish.jsp" <%=navPub%>>发布物品</a>
      <c:choose>
        <c:when test="${sessionScope.user != null}">
          <a href="<%=ctx%>/MyOrdersServlet" <%=navOrder%>>我的订单</a>
          <a href="<%=ctx%>/MyFavoriteServlet" <%=navFav%>>我的收藏</a>
          <a href="<%=ctx%>/MyGoodsServlet" <%=navGoods%>>我发布的</a>
          <c:if test="${sessionScope.user.role == '管理员'}">
            <a href="<%=ctx%>/AdminServlet" <%=navAdmin%>>后台管理</a>
          </c:if>
          <span class="user-hi">你好，${sessionScope.user.name}</span>
          <a href="<%=ctx%>/LogoutServlet">退出</a>
        </c:when>
        <c:otherwise>
          <a href="<%=ctx%>/login.jsp" <%=navLogin%>>登录</a>
          <a href="<%=ctx%>/register.jsp" <%=navReg%>>注册</a>
        </c:otherwise>
      </c:choose>
    </div>
  </div>
</div>
