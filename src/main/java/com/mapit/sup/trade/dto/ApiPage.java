package com.mapit.sup.trade.dto;

import java.util.List;


public class ApiPage<T> {
public List<T> content;
public long totalElements;
public int totalPages;
public int page;
public int size;

public boolean status;
public String message;

}
