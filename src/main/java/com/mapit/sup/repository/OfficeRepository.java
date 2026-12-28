package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.entity.Office;

@Repository
public interface OfficeRepository extends JpaRepository<Office, Long> {
  //  Optional<Office> findById(Long officeId); // inherited, but explicit is fine
    Office findByOfficeId(Long officeId);     // if legacy code needs it
    List<Office> findByOfficeTypeId(Long officeTypeId);
}
