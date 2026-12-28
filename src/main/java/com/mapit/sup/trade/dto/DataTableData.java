package com.mapit.sup.trade.dto;

import java.util.Collections;
import java.util.List;

/**
 * DataTables-style payload placed under {@link ApiResponse#getData()} for admin grids.
 */
public class DataTableData<T> {
	private List<T> aaData;
	private long iTotalRecords;
	private long iTotalDisplayRecords;
	private String sEcho;

	public DataTableData() {
	}

	public DataTableData(List<T> aaData, long iTotalRecords, long iTotalDisplayRecords) {
		this.aaData = aaData;
		this.iTotalRecords = iTotalRecords;
		this.iTotalDisplayRecords = iTotalDisplayRecords;
	}

	public static <T> DataTableData<T> of(List<T> rows, long total) {
		List<T> safe = rows != null ? rows : Collections.emptyList();
		return new DataTableData<>(safe, total, total);
	}

	public static <T> DataTableData<T> of(List<T> rows, long totalRecords, long totalDisplayRecords) {
		List<T> safe = rows != null ? rows : Collections.emptyList();
		return new DataTableData<>(safe, totalRecords, totalDisplayRecords);
	}

	public List<T> getAaData() {
		return aaData;
	}

	public void setAaData(List<T> aaData) {
		this.aaData = aaData;
	}

	public long getiTotalRecords() {
		return iTotalRecords;
	}

	public void setiTotalRecords(long iTotalRecords) {
		this.iTotalRecords = iTotalRecords;
	}

	public long getiTotalDisplayRecords() {
		return iTotalDisplayRecords;
	}

	public void setiTotalDisplayRecords(long iTotalDisplayRecords) {
		this.iTotalDisplayRecords = iTotalDisplayRecords;
	}

	public String getsEcho() {
		return sEcho;
	}

	public void setsEcho(String sEcho) {
		this.sEcho = sEcho;
	}
}
