/*
 * package com.mapit.sup.service.impl;
 * 
 * import java.util.Date; import java.util.List;
 * 
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.stereotype.Service;
 * 
 * import com.mapit.sup.dto.SULMBankdetailsDto; import
 * com.mapit.sup.entity.SULMBankBranchDetails; import
 * com.mapit.sup.entity.SULMBankMaster; import
 * com.mapit.sup.repository.SULMBankDetailsRepository; import
 * com.mapit.sup.service.SULMBankBranchDetailsService; import
 * com.mapit.sup.service.SulmBankDataService;
 * 
 * @Service public class SULMBankBranchDetailsServiceImpl implements
 * SULMBankBranchDetailsService {
 * 
 * @Autowired private SULMBankDetailsRepository sULMBankDetailsRepository;
 * 
 * @Autowired private SulmBankDataService sulmBankDataService;
 * 
 * @Override public SULMBankBranchDetails saveIfscCode(SULMBankdetailsDto
 * sULMBankdetailsDto) { SULMBankBranchDetails sulmBankBranchDetails = new
 * SULMBankBranchDetails();
 * sulmBankBranchDetails.setBranchCode(sULMBankdetailsDto.getBranchCode());
 * sulmBankBranchDetails.setIfsc_Code(sULMBankdetailsDto.getIfscCode());
 * sulmBankBranchDetails.setBranchName(sULMBankdetailsDto.getBankName());
 * SULMBankMaster sULMBankMaster =
 * sulmBankDataService.findById(sULMBankdetailsDto.getBankCode());
 * sulmBankBranchDetails.setsULMBankMaster(sULMBankMaster);
 * sulmBankBranchDetails.setBankAddress(sULMBankdetailsDto.getBranchAddress());
 * sulmBankBranchDetails.setBranchName(sULMBankdetailsDto.getBranchName());
 * sulmBankBranchDetails.setPinCode(sULMBankdetailsDto.getPinCode());
 * sulmBankBranchDetails.setUlbCode(sULMBankdetailsDto.getUlbCode());
 * sulmBankBranchDetails.setDistrictCode(Long.valueOf(1));
 * sulmBankBranchDetails.setStateCode(Long.valueOf("23"));
 * sulmBankBranchDetails.setStatus(Long.valueOf("0"));
 * sulmBankBranchDetails.setCreatedBy(String.valueOf("srlm_controllerfinance"));
 * sulmBankBranchDetails.setDoe(String.valueOf(new Date()));
 * sulmBankBranchDetails.setBranchHolderType(String.valueOf("U")); return
 * sULMBankDetailsRepository.save(sulmBankBranchDetails); }
 * 
 * 
 * @Override public SULMBankBranchDetails updateIfcsCode(SULMBankBranchDetails
 * sULMBankBranchDetails, SULMBankdetailsDto sULMBankdetailsDto) { // TODO
 * Auto-generated method stub return null; }
 * 
 * 
 * @Override public List<SULMBankBranchDetails> findAll() { // TODO
 * Auto-generated method stub return sULMBankDetailsRepository.findAll(); }
 * 
 * }
 */