package com.mapit.sup.trade.serviceimpl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.SMSBean;
import com.mapit.sup.service.impl.SMSServiceImpl;
import com.mapit.sup.trade.entity.SmsTemplateEntity;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.repository.SmsTemplateRepository;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;

@Service
public class SendSmsMessage implements SendSmsMessageNotifications {

	private static final Logger log = LoggerFactory.getLogger(SendSmsMessage.class);

	private final SmsTemplateRepository templateRepository;
	private final SMSServiceImpl smsServiceImpl;

	public SendSmsMessage(SmsTemplateRepository templateRepository, SMSServiceImpl smsServiceImpl) {
		this.templateRepository = templateRepository;
		this.smsServiceImpl = smsServiceImpl;
	}

	@Override
	@Async
	public void sendSmsMessage(SmsEvent event, String languageCode, String mobileNumber, List<String> variables) {

		try {
			mobileNumber = normalizeMobile(mobileNumber);
			validateInput(event, languageCode, mobileNumber);

			SmsTemplateEntity template = resolveTemplate(event, languageCode);

			List<String> vars = variables != null ? variables : Collections.emptyList();

			String finalMessage = applyVariables(template.getMessageText(), vars);

			SMSBean smsBean = new SMSBean();
			smsBean.setSmsText(finalMessage);
			smsBean.setMobileNumber(mobileNumber);
			smsBean.setTemplateid(template.getTemplateId());

			smsServiceImpl.sendSingleUnicodeSMS(smsBean);

			log.info("SMS sent | event={} | templateId={} | mobile={}", event, template.getTemplateId(),
					maskMobile(mobileNumber));

		} catch (Exception ex) {
			log.error("SMS send failed | event={} | mobile={}", event, maskMobile(mobileNumber), ex);
		}
	}

	private SmsTemplateEntity resolveTemplate(SmsEvent event, String languageCode) {

		Optional<SmsTemplateEntity> template = templateRepository.findByEventAndLanguageCodeAndIsActive(event.dbValue(),
				languageCode, true);

		if (!template.isPresent() && !"en".equalsIgnoreCase(languageCode)) {
			log.warn("SMS template not found for event={} lang={}, falling back to EN", event, languageCode);
			template = templateRepository.findByEventAndLanguageCodeAndIsActive(event.dbValue(), "en", true);
		}

		return template.orElseThrow(() -> new IllegalStateException("No SMS template found for event=" + event));
	}

	private String applyVariables(String template, List<String> values) {
		String result = template;

		for (int i = 0; i < values.size(); i++) {
			String value = values.get(i) != null ? values.get(i) : "";
			result = result.replace("{{" + (i + 1) + "}}", value);
		}

		return result;
	}

	private void validateInput(SmsEvent event, String languageCode, String mobileNumber) {

		if (event == null) {
			throw new IllegalArgumentException("Event is mandatory");
		}
		if (languageCode == null || languageCode.trim().isEmpty()) {
			throw new IllegalArgumentException("Language code is mandatory");
		}
		if (mobileNumber == null || !mobileNumber.matches("^\\d{10}$")) {
			throw new IllegalArgumentException("Invalid mobile number");
		}
	}

	private String normalizeMobile(String mobileNumber) {
		if (mobileNumber == null) {
			throw new IllegalArgumentException("Mobile number is null");
		}

		mobileNumber = mobileNumber.trim();

		if (mobileNumber.matches("^\\d{10}$")) {
			return mobileNumber;
		}

		if (mobileNumber.matches("^91\\d{10}$")) {
			return mobileNumber.substring(2);
		}

		throw new IllegalArgumentException("Invalid mobile number format");
	}

	private String maskMobile(String mobile) {
		if (mobile == null || mobile.length() < 4) {
			return "XXXX";
		}
		return "XXXX" + mobile.substring(mobile.length() - 4);
	}
}
