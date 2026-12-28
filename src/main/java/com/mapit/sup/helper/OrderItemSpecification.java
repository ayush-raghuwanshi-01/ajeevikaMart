package com.mapit.sup.helper;

import java.time.LocalDateTime;
import java.time.Month;

import org.springframework.data.jpa.domain.Specification;

import com.mapit.sup.trade.entity.OrderItem;

public class OrderItemSpecification {

	public static Specification<OrderItem> betweenOrderDates(LocalDateTime start, LocalDateTime end) {
		return (root, query, cb) -> cb.between(root.get("order").get("orderDate"), start, end);
	}

	public static Specification<OrderItem> hasProductCategory(Long categoryId) {

		return (root, query, cb) -> cb.isTrue(cb.literal(true));
	}
	
	
	public static String getFinancialYear(LocalDateTime date) {
        int year = date.getYear();
        int month = date.getMonthValue();
        
        if (month >= Month.APRIL.getValue()) {
           
            return year + "-" + String.valueOf(year + 1).substring(2);
        } else {
            
            return String.valueOf(year - 1) + "-" + String.valueOf(year).substring(2);
        }
    }
	
	
}
