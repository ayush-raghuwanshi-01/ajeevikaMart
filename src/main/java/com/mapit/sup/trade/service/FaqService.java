package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.dto.FaqRequestDTO;
import com.mapit.sup.trade.entity.Faq_master;

public interface FaqService {
	Faq_master createFaq(FaqRequestDTO dto);

	List<FaqRequestDTO> getFaqs();
	List<FaqRequestDTO> getFaqsadmin();
    Faq_master updateFaq(Long id, FaqRequestDTO dto);

    void deleteFaq(Long id);
}
