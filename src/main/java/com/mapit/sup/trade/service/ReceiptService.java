package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.dto.ReceiptRequestDto;
import com.mapit.sup.trade.dto.ReceiptResponseDto;

public interface ReceiptService {

     List<ReceiptResponseDto> addReceipt(ReceiptRequestDto receiptRequestDto);

     List<ReceiptResponseDto> getAllReceiptReport(Long warehouseId , Boolean isWarehouseUser);

     List<ReceiptResponseDto> getReceiptByReceiptNo(Long receiptNo);

     List<ReceiptResponseDto> getReceiptByPsmId(Long psmId ,Long warehouseId);

//     byte[] generateReceiptPdf(Long receiptNo);

}
