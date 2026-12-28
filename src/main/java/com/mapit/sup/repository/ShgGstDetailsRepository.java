package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.entity.SHGRegistrationDetails;
import com.mapit.sup.entity.ShgGstDetails;

@Repository
public interface ShgGstDetailsRepository extends JpaRepository<ShgGstDetails, Integer> {
    ShgGstDetails findByShgRegistrationId(Integer shgRegistrationId);
   
}