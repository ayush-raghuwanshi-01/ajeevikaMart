package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.trade.entity.Pincode;

public interface MstPincodeRepository extends JpaRepository<Pincode, Integer> {
    List<Pincode> findByPincode(Long pincode);
}