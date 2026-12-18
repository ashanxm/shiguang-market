package com.secondhand.util;

/** 简单分页工具 */
public class Page {
    private int currentPage = 1;   // 当前页
    private int pageSize = 8;      // 每页条数
    private int totalRecords = 0;  // 总记录数
    private int totalPages = 0;    // 总页数

    public Page() {}

    public Page(int currentPage, int pageSize, int totalRecords) {
        this.currentPage = Math.max(currentPage, 1);
        this.pageSize = pageSize;
        this.totalRecords = totalRecords;
        this.totalPages = (int) Math.ceil((double) totalRecords / pageSize);
        if (this.totalPages > 0 && this.currentPage > this.totalPages) {
            this.currentPage = this.totalPages;
        }
    }

    public int getStart() {
        return (currentPage - 1) * pageSize;
    }

    public int getCurrentPage() { return currentPage; }
    public void setCurrentPage(int currentPage) { this.currentPage = currentPage; }
    public int getPageSize() { return pageSize; }
    public void setPageSize(int pageSize) { this.pageSize = pageSize; }
    public int getTotalRecords() { return totalRecords; }
    public void setTotalRecords(int totalRecords) { this.totalRecords = totalRecords; }
    public int getTotalPages() { return totalPages; }
    public void setTotalPages(int totalPages) { this.totalPages = totalPages; }
    public boolean hasPrev() { return currentPage > 1; }
    public boolean hasNext() { return currentPage < totalPages; }
}
