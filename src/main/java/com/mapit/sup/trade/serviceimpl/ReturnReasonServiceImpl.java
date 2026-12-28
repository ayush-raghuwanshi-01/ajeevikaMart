package com.mapit.sup.trade.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.ReturnReasonDTO;
import com.mapit.sup.trade.repository.ReturnReasonRepository;
import com.mapit.sup.trade.service.ReturnReasonService;

@Service
public class ReturnReasonServiceImpl implements ReturnReasonService {

    @Autowired
    private ReturnReasonRepository repository;

//    @Override
//    public List<Map<String, Object>> getAllReasons() {
//        return repository.findAllActiveReasons();
//    }
    
    @Override
    public List<ReturnReasonDTO> getAllReasons() {
        return repository.findAllActiveReasons();
    }

}
