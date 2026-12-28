package com.mapit.sup.trade.serviceimpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.trade.dto.OdopDTO;
import com.mapit.sup.trade.entity.OdopMaster;
import com.mapit.sup.trade.repository.OdopRepository;
import com.mapit.sup.trade.service.OdopService;



@Service
public class OdopServiceImpl implements OdopService {

	public static final Logger logger = LoggerFactory.getLogger(OdopServiceImpl.class);
	
	@Value("${odop.image.base-path}")
	private String basePath;

	@Autowired
	private OdopRepository repo;

	public List<OdopDTO> getAllOdop() {
		List<OdopDTO> list = new ArrayList<>();
		for (OdopMaster e : repo.findAll()) {
			list.add(convertToDTO(e));
		}
		return list;
	}
	
	public OdopDTO getByDistrict(String district) {
	    if (district == null) return null;
	    String normalized = district.trim();
	    if (normalized.isEmpty()) return null;
	    return repo.findByDemographyNameEng(normalized).map(this::convertToDTO).orElse(null);
	}

	/*
	 * public OdopDTO getByDistrict(String district) { return
	 * repo.findByDemographyNameEng(district).map(this::convertToDTO).orElse(null);
	 * }
	 */

	private OdopDTO convertToDTO(OdopMaster odop) {
	//	String safeFolder = odop.getDemographyNameEng().replaceAll("[^A-Za-z0-9 _.-]", "").trim();
		String base = "/images/" + odop.getDemographyNameEng() + "/";

		OdopDTO dto = new OdopDTO();
		dto.setId(odop.getId());
		dto.setDemographyNameEng(odop.getDemographyNameEng());
		dto.setDemographyNameHi(odop.getDemographyNameHi());
		dto.setOdopClusterDpiit(odop.getOdopClusterDpiit());
		dto.setOdopClusterMofpi(odop.getOdopClusterMofpi());
		dto.setClusterTypeDpiit(odop.getClusterTypeDpiit());
		dto.setClusterTypeMofpi(odop.getClusterTypeMofpi());
		dto.setDescriptionDpiit(odop.getDescriptionDpiit());
		dto.setDescriptionMofpi(odop.getDescriptionMofpi());

		dto.setImage1Dpiit(base + "dpiit/" + odop.getImage1Dpiit());
		dto.setImage2Dpiit(base + "dpiit/" + odop.getImage2Dpiit());
		dto.setImage3Dpiit(base + "dpiit/" + odop.getImage3Dpiit());

		dto.setImage1Mofpi(base + "mofpi/" + odop.getImage1Mofpi());
		dto.setImage2Mofpi(base + "mofpi/" + odop.getImage2Mofpi());
		dto.setImage3Mofpi(base + "mofpi/" + odop.getImage3Mofpi());

		return dto;
	}

	// - form
	public void updateOdop(Long id, OdopDTO dto) throws IOException {

		Optional<OdopMaster> o = repo.findById(id);
		 
		if(o.isPresent()) {
			OdopMaster odop = o.get();
			String districtName = odop.getDemographyNameEng();

			// text data
			odop.setOdopClusterDpiit(dto.getOdopClusterDpiit());
			odop.setOdopClusterMofpi(dto.getOdopClusterMofpi());
			odop.setClusterTypeDpiit(dto.getClusterTypeDpiit());
			odop.setClusterTypeMofpi(dto.getClusterTypeMofpi());
			odop.setDescriptionDpiit(dto.getDescriptionDpiit());
			odop.setDescriptionMofpi(dto.getDescriptionMofpi());

			// DPIIT imagess
			saveImage(dto.getImage1DpiitMultipart(), districtName, "dpiit", odop::setImage1Dpiit);
			saveImage(dto.getImage2DpiitMultipart(), districtName, "dpiit", odop::setImage2Dpiit);
			saveImage(dto.getImage3DpiitMultipart(), districtName, "dpiit", odop::setImage3Dpiit);

			// MOFPI images
			saveImage(dto.getImage1MofpiMultipart(), districtName, "mofpi", odop::setImage1Mofpi);
			saveImage(dto.getImage2MofpiMultipart(), districtName, "mofpi", odop::setImage2Mofpi);

			saveImage(dto.getImage3MofpiMultipart(), districtName, "mofpi", odop::setImage3Mofpi);

			repo.save(odop);
		}
		
	}

	private void saveImage(MultipartFile file, String district, String type, Consumer<String> dbSetter)
			throws IOException {

		logger.info("===== SAVE IMAGE START =====");

		try {

			if (file == null) {
				logger.warn("File is NULL");
				return;
			}

			if (file.isEmpty()) {
				logger.warn("File is EMPTY");
				return;
			}

			logger.info("Original File Name : {}", file.getOriginalFilename());
			logger.info("File Size          : {}", file.getSize());
			logger.info("District           : {}", district);
			logger.info("Type               : {}", type);
			logger.info("Base Path          : {}", basePath);

			String originalFileName = file.getOriginalFilename();
			String timestamp = String.valueOf(System.currentTimeMillis());

			// unique file name
			String fileName = timestamp + "_" + originalFileName;

			logger.info("Generated File Name : {}", fileName);

			// folder create
			java.nio.file.Path dirPath = Paths.get(basePath, district, type);

			logger.info("Directory Path : {}", dirPath.toAbsolutePath());

			Files.createDirectories(dirPath);

			logger.info("Directory created/already exists");

			// file save with unique name
			java.nio.file.Path filePath = dirPath.resolve(fileName);

			logger.info("Final File Path : {}", filePath.toAbsolutePath());

			Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

			logger.info("File copied successfully");

			logger.info("File Exists After Save : {}", Files.exists(filePath));

			// DB save
			dbSetter.accept(fileName);

			logger.info("File name saved in DB");

			logger.info("===== SAVE IMAGE END =====");

		} catch (Exception e) {

			logger.error("===== SAVE IMAGE FAILED =====");
			logger.error("Error Message : {}", e.getMessage(), e);
			logger.error("District      : {}", district);
			logger.error("Type          : {}", type);
			logger.error("Base Path     : {}", basePath);

			throw e;
		}
	}

}