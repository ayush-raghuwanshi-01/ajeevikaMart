package com.mapit.sup.trade.serviceimpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.FaqRequestDTO;
import com.mapit.sup.trade.entity.Faq_master;
import com.mapit.sup.trade.repository.FaqRepository;
import com.mapit.sup.trade.service.FaqService;

@Service
public class FaqServiceImpl implements FaqService {

	@Autowired
	private FaqRepository faqRepository;

	@Override
	public Faq_master createFaq(FaqRequestDTO dto) {
		Faq_master faq = new Faq_master();
		faq.setQuestionEn(dto.getQuestionEn());
		faq.setAnswerEn(dto.getAnswerEn());
		faq.setQuestionHi(dto.getQuestionHi());
		faq.setAnswerHi(dto.getAnswerHi());
		faq.setIsActive(dto.getIsActive() != null ? dto.getIsActive() : true);
		return faqRepository.save(faq);
	}

	@Override
	public List<FaqRequestDTO> getFaqs() {
	    return faqRepository.findByIsActiveTrue().stream().map(faq -> {
	        FaqRequestDTO dto = new FaqRequestDTO();
	        dto.setId(faq.getId());
	        dto.setQuestionEn(faq.getQuestionEn());
	        dto.setAnswerEn(faq.getAnswerEn());
	        dto.setQuestionHi(faq.getQuestionHi());
	        dto.setAnswerHi(faq.getAnswerHi());
	        return dto;
	    }).collect(Collectors.toList());
	}
	@Override
	public List<FaqRequestDTO> getFaqsadmin() {
	    return faqRepository.findAll().stream().map(faq -> {
	        FaqRequestDTO dto = new FaqRequestDTO();
	        dto.setId(faq.getId());
	        dto.setQuestionEn(faq.getQuestionEn());
	        dto.setAnswerEn(faq.getAnswerEn());
	        dto.setQuestionHi(faq.getQuestionHi());
	        dto.setAnswerHi(faq.getAnswerHi());
	        dto.setIsActive(faq.getIsActive());
	        return dto;
	    }).collect(Collectors.toList());
	}

	@Override
	public Faq_master updateFaq(Long id, FaqRequestDTO dto) {

		Optional<Faq_master> o = faqRepository.findById(id);

		if (o.isEmpty()) {
			throw new RuntimeException("FAQ not found");
		}
		Faq_master faq = o.get();
		faq.setQuestionEn(dto.getQuestionEn());
		faq.setAnswerEn(dto.getAnswerEn());
		faq.setQuestionHi(dto.getQuestionHi());
		faq.setAnswerHi(dto.getAnswerHi());
		faq.setIsActive(dto.getIsActive());
		Faq_master save = faqRepository.save(faq);
		return save;
	}
	
	@Override
	public void deleteFaq(Long id) {
	    if (!faqRepository.existsById(id)) {
	        throw new RuntimeException("FAQ not found with id: " + id);
	    }

	    faqRepository.deleteById(id);
	}

}
