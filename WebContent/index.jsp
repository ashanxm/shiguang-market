<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ page import="java.util.List,com.secondhand.bean.Category,com.secondhand.bean.Goods,com.secondhand.dao.CategoryDao,com.secondhand.dao.GoodsDao,com.secondhand.dao.UserDao,com.secondhand.util.Page" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%
  request.setAttribute("categories", new CategoryDao().findAll());
  if (request.getAttribute("goodsList") == null) {
    // 直接访问首页时加载第一页在售商品
    GoodsDao gdao = new GoodsDao();
    Page pg = new Page(1, 8, gdao.count("", 0, null, null));
    request.setAttribute("goodsList", gdao.findByPage("", 0, null, null, pg));
    request.setAttribute("page", pg);
    // 首页氛围数据：热门推荐 + 平台统计
    request.setAttribute("hotList", gdao.findHot(6));
    request.setAttribute("onSale", gdao.count("", 0, null, null));
    request.setAttribute("userCount", new UserDao().findAll().size());
    List<Category> cates = (List<Category>) request.getAttribute("categories");
    request.setAttribute("cateCount", cates == null ? 0 : cates.size());
  }
%>
<c:set var="title" value="首页 - 拾光集市" scope="request"/>
<%@ include file="header.jsp" %>
<div class="wrap main">

  <!-- ===== Hero 横幅 ===== -->
  <section class="hero">
    <div class="hero-text">
      <div class="hero-brand">拾光集市 · 校园二手交易平台</div>
      <h1>让闲置好物，<em>流转起来</em></h1>
      <p>教材 · 数码 · 生活用品 —— 学长学姐的宝贝，等你低价捡漏</p>
      <div class="hero-cta">
        <a class="btn btn-orange hero-btn" href="<%=request.getContextPath()%>/publish.jsp">＋ 立即发布</a>
        <a class="btn hero-ghost" href="#goods">随便逛逛 ↓</a>
      </div>
      <div class="hero-chips">
        <a class="chip" href="<%=request.getContextPath()%>/GoodsListServlet">🏷 全部</a>
        <c:forEach items="${categories}" var="c">
          <a class="chip" href="<%=request.getContextPath()%>/GoodsListServlet?cateId=${c.cateId}">${c.cateName}</a>
        </c:forEach>
      </div>
    </div>
    <svg class="hero-deco" viewBox="0 0 220 190" aria-hidden="true">
      <circle cx="168" cy="42" r="26" fill="rgba(255,255,255,.14)"/>
      <circle cx="34" cy="150" r="18" fill="rgba(255,255,255,.10)"/>
      <circle cx="196" cy="140" r="10" fill="rgba(255,214,150,.55)"/>
      <g transform="translate(62,38)">
        <rect x="0" y="26" width="96" height="82" rx="14" fill="rgba(255,255,255,.92)"/>
        <path d="M28 26 v-6 a20 20 0 0 1 40 0 v6" fill="none" stroke="rgba(255,255,255,.92)" stroke-width="9" stroke-linecap="round"/>
        <rect x="0" y="26" width="96" height="30" rx="14" fill="rgba(192,86,33,.85)"/>
        <text x="48" y="78" text-anchor="middle" font-size="30" fill="#0B7A66" font-weight="bold">₂</text>
        <text x="48" y="52" text-anchor="middle" font-size="17" fill="#fff" font-weight="bold">¥</text>
      </g>
    </svg>
  </section>

  <!-- ===== 平台数据条 ===== -->
  <div class="hero-stats">
    <div class="hstat"><b>${onSale}</b><span>在售好物</span></div>
    <div class="hstat"><b>${userCount}</b><span>注册同学</span></div>
    <div class="hstat"><b>${cateCount}</b><span>物品分类</span></div>
    <div class="hstat"><b>♻️</b><span>循环利用 · 绿色校园</span></div>
  </div>

  <!-- ===== 热门推荐（横滑） ===== -->
  <c:if test="${not empty hotList}">
  <section class="hot-bar">
    <div class="hot-head">
      <h2>🔥 热门推荐</h2><span>大家都在看</span>
    </div>
    <div class="hot-scroll">
      <c:forEach items="${hotList}" var="h">
        <a class="hot-card" href="<%=request.getContextPath()%>/GoodsDetailServlet?goodsId=${h.goodsId}">
          <img src="<%=request.getContextPath()%>/${empty h.image ? 'css/default.svg' : h.image}" alt="${h.name}" loading="lazy">
          <div class="hot-name">${h.name}</div>
          <div class="hot-meta">
            <span class="hot-price">¥${h.price}</span>
            <span class="hot-views">👁 ${h.viewCount}</span>
          </div>
        </a>
      </c:forEach>
    </div>
  </section>
  </c:if>

  <div class="layout" id="goods">
    <div class="sidebar">
      <h3>物品分类</h3>
      <ul>
        <li class="${param.cateId == null || param.cateId == '0' ? 'on' : ''}"><a href="<%=request.getContextPath()%>/GoodsListServlet">全部物品</a></li>
        <c:forEach items="${categories}" var="c">
          <li class="${param.cateId == c.cateId ? 'on' : ''}">
            <a href="<%=request.getContextPath()%>/GoodsListServlet?cateId=${c.cateId}&keyword=${keyword}">${c.cateName}</a>
          </li>
        </c:forEach>
      </ul>
    </div>
    <div class="content">
      <h2>在售物品名录</h2>
      <c:if test="${not empty msg}"><div class="msg">${msg}</div></c:if>
      <form class="searchbar" method="get" action="<%=request.getContextPath()%>/GoodsListServlet">
        <input type="text" name="keyword" value="${keyword}" placeholder="搜索名称或描述关键词">
        <input type="number" step="0.01" min="0" name="minPrice" value="${minPrice}" placeholder="最低价" style="max-width:92px">
        <span class="price-sep">–</span>
        <input type="number" step="0.01" min="0" name="maxPrice" value="${maxPrice}" placeholder="最高价" style="max-width:92px">
        <input type="hidden" name="cateId" value="${cateId}">
        <button class="btn" type="submit">检索</button>
      </form>
      <c:choose>
        <c:when test="${empty goodsList}">
          <div class="empty">暂无在售物品，<a href="<%=request.getContextPath()%>/publish.jsp">去发布一件</a>吧</div>
        </c:when>
        <c:otherwise>
          <div class="goods-grid">
            <c:forEach items="${goodsList}" var="g">
              <article class="goods-card">
                <a class="card-media" href="<%=request.getContextPath()%>/GoodsDetailServlet?goodsId=${g.goodsId}" aria-label="查看 ${g.name}">
                  <c:choose>
                    <c:when test="${not empty g.image}">
                      <img src="<%=request.getContextPath()%>/${g.image}" alt="${g.name}" loading="lazy">
                    </c:when>
                    <c:otherwise>
                      <img src="<%=request.getContextPath()%>/css/default.svg" alt="${g.name}" loading="lazy">
                    </c:otherwise>
                  </c:choose>
                  <span class="card-cate">${g.cateName}</span>
                  <c:if test="${not empty g.oldPrice and g.oldPrice > g.price}">
                    <span class="card-save">省 <fmt:formatNumber value="${g.oldPrice - g.price}" maxFractionDigits="1"/> 元</span>
                  </c:if>
                </a>
                <div class="card-body">
                  <div class="card-title"><a href="<%=request.getContextPath()%>/GoodsDetailServlet?goodsId=${g.goodsId}">${g.name}</a></div>
                  <div class="card-price">¥${g.price}
                    <c:if test="${not empty g.oldPrice}"><small>¥${g.oldPrice}</small></c:if>
                  </div>
                  <div class="card-meta">
                    <span class="card-cond">${g.condition}</span>
                    <span class="card-time"><fmt:formatDate value="${g.pubTime}" pattern="MM-dd HH:mm"/></span>
                    <span class="card-views" title="浏览量">👁 ${g.viewCount}</span>
                  </div>
                </div>
              </article>
            </c:forEach>
          </div>
          <div class="pager">
            <c:if test="${page.currentPage > 1}">
              <a href="<%=request.getContextPath()%>/GoodsListServlet?page=${page.currentPage-1}&keyword=${keyword}&cateId=${cateId}&minPrice=${minPrice}&maxPrice=${maxPrice}">上一页</a>
            </c:if>
            <c:forEach begin="1" end="${page.totalPages}" var="i">
              <a class="${i == page.currentPage ? 'cur' : ''}" href="<%=request.getContextPath()%>/GoodsListServlet?page=${i}&keyword=${keyword}&cateId=${cateId}&minPrice=${minPrice}&maxPrice=${maxPrice}">${i}</a>
            </c:forEach>
            <c:if test="${page.currentPage < page.totalPages}">
              <a href="<%=request.getContextPath()%>/GoodsListServlet?page=${page.currentPage+1}&keyword=${keyword}&cateId=${cateId}&minPrice=${minPrice}&maxPrice=${maxPrice}">下一页</a>
            </c:if>
            <span style="margin-left:10px;color:#666">共 ${page.totalRecords} 件</span>
          </div>
        </c:otherwise>
      </c:choose>
    </div>
  </div>
</div>
<%@ include file="footer.jsp" %>
