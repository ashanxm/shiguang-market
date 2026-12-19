<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="title" value="后台管理 - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">
  <div class="content">
    <h2>后台管理</h2>
    <div class="stat-cards">
      <div class="stat-card"><div class="num">${users.size()}</div><div class="label">注册用户</div></div>
      <div class="stat-card"><div class="num">${categories.size()}</div><div class="label">物品分类</div></div>
      <div class="stat-card"><div class="num">¥${totalDeal}</div><div class="label">累计成交金额</div></div>
      <div class="stat-card"><div class="num">${hotGoods.size()}</div><div class="label">热门物品统计</div></div>
    </div>

    <div class="sec">
      <h3>物品审核（待审核 ${pendingGoods.size()} 件）</h3>
      <c:choose>
        <c:when test="${empty pendingGoods}">
          <p style="color:#888">暂无待审核物品。</p>
        </c:when>
        <c:otherwise>
          <table class="list">
            <tr><th>编号</th><th>物品名称</th><th>分类</th><th>价格</th><th>发布人</th><th>操作</th></tr>
            <c:forEach items="${pendingGoods}" var="g">
              <tr>
                <td>${g.goodsId}</td>
                <td><a href="<%=request.getContextPath()%>/GoodsDetailServlet?goodsId=${g.goodsId}">${g.name}</a></td>
                <td>${g.cateName}</td>
                <td>¥${g.price}</td>
                <td>${g.sellerName}</td>
                <td>
                  <a class="btn btn-sm btn-green" href="<%=request.getContextPath()%>/AdminAuditServlet?action=audit&goodsId=${g.goodsId}">审核通过</a>
                  <a class="btn btn-sm btn-gray" href="<%=request.getContextPath()%>/AdminAuditServlet?action=reject&goodsId=${g.goodsId}" onclick="return confirm('确定驳回该物品？')">驳回</a>
                </td>
              </tr>
            </c:forEach>
          </table>
        </c:otherwise>
      </c:choose>
    </div>

    <div class="sec">
      <h3>各分类在售数量</h3>
      <table class="list">
        <tr><th>分类</th><th>在售数量</th></tr>
        <% for(com.secondhand.bean.Category c:new com.secondhand.dao.CategoryDao().findAll()){ %>
        <tr><td><%=c.getCateName()%></td><td><%=new com.secondhand.dao.GoodsDao().countByCate(c.getCateId())%></td></tr>
        <% } %>
      </table>
    </div>

    <div class="sec">
      <h3>热门物品排行（按浏览量）</h3>
      <table class="list">
        <tr><th>排名</th><th>物品</th><th>分类</th><th>价格</th><th>浏览量</th><th>操作</th></tr>
        <c:forEach items="${hotGoods}" var="g" varStatus="s">
          <tr>
            <td>${s.index+1}</td>
            <td>${g.name}</td>
            <td>${g.cateName}</td>
            <td class="price">¥${g.price}</td>
            <td>${g.viewCount}</td>
            <td>
              <a class="btn btn-sm btn-gray" href="<%=request.getContextPath()%>/AdminAuditServlet?action=off&goodsId=${g.goodsId}">下架</a>
              <a class="btn btn-sm btn-green" href="<%=request.getContextPath()%>/AdminAuditServlet?action=on&goodsId=${g.goodsId}">上架</a>
            </td>
          </tr>
        </c:forEach>
      </table>
    </div>

    <div class="sec">
      <h3>分类维护</h3>
      <form method="post" action="<%=request.getContextPath()%>/CategoryAddServlet" style="margin-bottom:12px">
        <input type="text" name="cateName" placeholder="新分类名称" style="padding:7px;border:1px solid #ccc;border-radius:4px">
        <button class="btn btn-sm" type="submit">新增分类</button>
      </form>
      <table class="list">
        <tr><th>编号</th><th>分类名称</th><th>排序号</th><th>操作</th></tr>
        <c:forEach items="${categories}" var="c">
          <tr>
            <td>${c.cateId}</td><td>${c.cateName}</td><td>${c.sortNo}</td>
            <td><a class="btn btn-sm btn-gray" href="<%=request.getContextPath()%>/AdminServlet">刷新</a></td>
          </tr>
        </c:forEach>
      </table>
    </div>

    <div class="sec">
      <h3>用户管理</h3>
      <table class="list">
        <tr><th>学号</th><th>姓名</th><th>学院</th><th>角色</th><th>信用分</th><th>注册时间</th><th>操作</th></tr>
        <c:forEach items="${users}" var="u">
          <tr>
            <td>${u.sno}</td><td>${u.name}</td><td>${u.college}</td><td>${u.role}</td>
            <td>${u.credit}</td><td>${u.regTime}</td>
            <td><c:if test="${u.sno != 'admin'}">
              <a class="btn btn-sm btn-gray" href="<%=request.getContextPath()%>/UserDeleteServlet?sno=${u.sno}" onclick="return confirm('确定删除该用户？')">删除</a>
            </c:if></td>
          </tr>
        </c:forEach>
      </table>
    </div>
  </div>
</div>
<%@ include file="footer.jsp" %>
