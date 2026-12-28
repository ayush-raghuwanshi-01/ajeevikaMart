package com.mapit.sup.trade.serviceimpl;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.SanctionOrderDetailsDto;
import com.mapit.sup.trade.entity.SanctionOrderMaster;
import com.mapit.sup.trade.entity.SanctionOrderMemberDetail;
import com.mapit.sup.trade.repository.SanctionOrderMasterRepository;
import com.mapit.sup.trade.repository.SanctionOrderMemberDetailRepository;
import com.mapit.sup.trade.service.SanctionOrderSerivce;

@Service
public class SanctionOrderSerivceImpl implements SanctionOrderSerivce {

    private final SanctionOrderMasterRepository masterRepository;
    private final SanctionOrderMemberDetailRepository detailRepository;

    public SanctionOrderSerivceImpl(SanctionOrderMasterRepository masterRepository,
                                    SanctionOrderMemberDetailRepository detailRepository) {
        this.masterRepository = masterRepository;
        this.detailRepository = detailRepository;
    }

    @Override
    public List<SanctionOrderDetailsDto> getSanctionOrders() {
        return masterRepository.findAll().stream()
                .sorted(Comparator.comparing(
                        SanctionOrderMaster::getCreatedAt,
                        Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SanctionOrderMemberDetail> getSanctionOrderMemberDetailBySONumber(Long soNo) {
        return detailRepository.findBySanctionOrderNumberOrderByIdAsc(soNo);
    }

    private SanctionOrderDetailsDto mapToDto(SanctionOrderMaster entity) {
        return new SanctionOrderDetailsDto(
                entity.getSanctionOrderNumber(),
                entity.getTotalOrderItems(),
                entity.getTotalBeneficiaries(),
                entity.getTotalAmount(),
                entity.getLocalStatus(),
                entity.getPushStatus(),
                entity.getPaymentStatus(),
                entity.getCreatedBy(),
                entity.getCreatedAt());
    }
}
