package com.mapit.sup.trade.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.CancellationReasonDTO;
import com.mapit.sup.trade.entity.CancellationReason;
import com.mapit.sup.trade.repository.CancellationReasonRepository;
import com.mapit.sup.trade.service.CancellationReasonService;

@Service
public class CancellationReasonServiceImpl implements CancellationReasonService {

 @Autowired
 private CancellationReasonRepository repository;

 @Override
 public List<CancellationReasonDTO> getAllActiveReasons() {
     // Fetch active cancellation reasons from the repository
     List<CancellationReason> reasons = repository.findByIsActiveTrueOrderByReasonIdAsc();

     // Map the entity to DTO
     return reasons.stream()
             .map(reason -> new CancellationReasonDTO(reason.getReasonId(), reason.getReasonText(),reason.getIsOther(),reason.getIsActive()))
             .collect(Collectors.toList());
 }
}

