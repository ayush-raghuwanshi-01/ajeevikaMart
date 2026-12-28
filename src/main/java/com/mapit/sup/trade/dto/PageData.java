package com.mapit.sup.trade.dto;

import java.util.List;

import org.springframework.data.domain.Page;

/**
 * Pagination payload placed under {@link ApiResponse#getData()}.
 */
public class PageData<T> {
	private List<T> content;
	private long totalElements;
	private int totalPages;
	private int page;
	private int size;

	public PageData() {
	}

	public PageData(List<T> content, long totalElements, int totalPages, int page, int size) {
		this.content = content;
		this.totalElements = totalElements;
		this.totalPages = totalPages;
		this.page = page;
		this.size = size;
	}

	public static <T> PageData<T> from(ApiPage<T> apiPage) {
		if (apiPage == null) {
			return new PageData<>(List.of(), 0, 0, 0, 0);
		}
		return new PageData<>(apiPage.content, apiPage.totalElements, apiPage.totalPages, apiPage.page, apiPage.size);
	}

	public static <T> PageData<T> from(Page<T> page) {
		if (page == null) {
			return new PageData<>(List.of(), 0, 0, 0, 0);
		}
		return new PageData<>(page.getContent(), page.getTotalElements(), page.getTotalPages(), page.getNumber(),
				page.getSize());
	}

	/** Build page payload from a slice + total (server-side grids). */
	public static <T> PageData<T> of(List<T> content, long totalElements, int page, int size) {
		List<T> safe = content != null ? content : List.of();
		int sz = Math.max(size, 0);
		int totalPages = sz > 0 ? (int) ((totalElements + sz - 1) / sz) : (totalElements > 0 ? 1 : 0);
		return new PageData<>(safe, totalElements, totalPages, Math.max(page, 0), sz);
	}

	/** DataTables-style start/length → page/size. */
	public static <T> PageData<T> ofDisplay(List<T> content, long totalElements, int displayStart, int displayLength) {
		int length = Math.max(displayLength, 0);
		int page = length > 0 ? Math.max(displayStart, 0) / length : 0;
		return of(content, totalElements, page, length);
	}

	public List<T> getContent() {
		return content;
	}

	public void setContent(List<T> content) {
		this.content = content;
	}

	public long getTotalElements() {
		return totalElements;
	}

	public void setTotalElements(long totalElements) {
		this.totalElements = totalElements;
	}

	public int getTotalPages() {
		return totalPages;
	}

	public void setTotalPages(int totalPages) {
		this.totalPages = totalPages;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}
}
