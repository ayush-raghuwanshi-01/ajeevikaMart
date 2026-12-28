package com.mapit.sup.trade.serviceimpl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.repository.OrderItemRepository;
import com.mapit.sup.trade.repository.ProductMasterRepository;
import com.mapit.sup.trade.service.HomeService;

@Service
public class HomeServiceImpl implements HomeService {

    @Autowired
    CustomerRepository customerRepository;

//    @Autowired
//    OrderRepository orderRepository;

    @Autowired
    ProductMasterRepository productMasterRepository;

    @Autowired
    OrderItemRepository orderItemRepository;

    @Override
    public Map<String, Long> getHomeDetails() {
        Map<String,Long> homeDetails=new HashMap<>();

        homeDetails.put("productsDelivered",orderItemRepository.totalProductsDelivered(6L)); // No. of Purchase Request
        homeDetails.put("registeredUser",customerRepository.count());//No. of Registered Buyers
        homeDetails.put("totalProduct",productMasterRepository.count());//Total products
        homeDetails.put("uniqueProduct",productMasterRepository.countUniqueProducts());//No. of unique products

        return homeDetails;
    }

}
