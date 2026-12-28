package com.mapit.sup.trade.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.mapit.sup.entity.DemoGraphyType;
import com.mapit.sup.entity.Demography;

@Entity
@Table(name = "tbl_odop_master")
public class OdopMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	

	@ManyToOne
	@JoinColumn(name = "demographyid", referencedColumnName = "demographyid")
	private Demography demography;
	
	@ManyToOne
	@JoinColumn(name = "demographytypeid", referencedColumnName = "demographytypeid")
	private DemoGraphyType demographyType;
	
//	@Column(name = "demographyid")
//	private Integer demographyid;
//
//	@Column(name = "demographytypeid")
//	private Integer demographytypeid;

	@Column(name = "demography_name_eng")
	private String demographyNameEng;

	@Column(name = "demography_name_hi")
	private String demographyNameHi;

	@Column(name = "odop_cluster_dpiit")
	private String odopClusterDpiit;

	@Column(name = "odop_cluster_mofpi")
	private String odopClusterMofpi;

	 @Column(name = "cluster_type_dpiit")
	    private String clusterTypeDpiit;

	    @Column(name = "cluster_type_mofpi")
	    private String clusterTypeMofpi;

	    @Column(name = "description_dpiit", length = 500)
	    private String descriptionDpiit;

	    @Column(name = "description_mofpi", length = 500)
	    private String descriptionMofpi;

	    // DPIIT IMAGES
	    @Column(name = "image1_dpiit")
	    private String image1Dpiit;

	    @Column(name = "image2_dpiit")
	    private String image2Dpiit;

	    @Column(name = "image3_dpiit")
	    private String image3Dpiit;

	    // MOFPI IMAGES
	    @Column(name = "image1_mofpi")
	    private String image1Mofpi;

	    @Column(name = "image2_mofpi")
	    private String image2Mofpi;

	    @Column(name = "image3_mofpi")
	    private String image3Mofpi;

	public OdopMaster() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OdopMaster(Long id, Demography demography, DemoGraphyType demographyType, String demographyNameEng,
			String demographyNameHi, String odopClusterDpiit, String odopClusterMofpi, String clusterTypeDpiit,
			String clusterTypeMofpi, String descriptionDpiit, String descriptionMofpi, String image1Dpiit,
			String image2Dpiit, String image3Dpiit, String image1Mofpi, String image2Mofpi, String image3Mofpi) {
		super();
		this.id = id;
		this.demography = demography;
		this.demographyType = demographyType;
		this.demographyNameEng = demographyNameEng;
		this.demographyNameHi = demographyNameHi;
		this.odopClusterDpiit = odopClusterDpiit;
		this.odopClusterMofpi = odopClusterMofpi;
		this.clusterTypeDpiit = clusterTypeDpiit;
		this.clusterTypeMofpi = clusterTypeMofpi;
		this.descriptionDpiit = descriptionDpiit;
		this.descriptionMofpi = descriptionMofpi;
		this.image1Dpiit = image1Dpiit;
		this.image2Dpiit = image2Dpiit;
		this.image3Dpiit = image3Dpiit;
		this.image1Mofpi = image1Mofpi;
		this.image2Mofpi = image2Mofpi;
		this.image3Mofpi = image3Mofpi;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Demography getDemography() {
		return demography;
	}

	public void setDemography(Demography demography) {
		this.demography = demography;
	}

	public DemoGraphyType getDemographyType() {
		return demographyType;
	}

	public void setDemographyType(DemoGraphyType demographyType) {
		this.demographyType = demographyType;
	}

	public String getDemographyNameEng() {
		return demographyNameEng;
	}

	public void setDemographyNameEng(String demographyNameEng) {
		this.demographyNameEng = demographyNameEng;
	}

	public String getDemographyNameHi() {
		return demographyNameHi;
	}

	public void setDemographyNameHi(String demographyNameHi) {
		this.demographyNameHi = demographyNameHi;
	}

	public String getOdopClusterDpiit() {
		return odopClusterDpiit;
	}

	public void setOdopClusterDpiit(String odopClusterDpiit) {
		this.odopClusterDpiit = odopClusterDpiit;
	}

	public String getOdopClusterMofpi() {
		return odopClusterMofpi;
	}

	public void setOdopClusterMofpi(String odopClusterMofpi) {
		this.odopClusterMofpi = odopClusterMofpi;
	}

	public String getClusterTypeDpiit() {
		return clusterTypeDpiit;
	}

	public void setClusterTypeDpiit(String clusterTypeDpiit) {
		this.clusterTypeDpiit = clusterTypeDpiit;
	}

	public String getClusterTypeMofpi() {
		return clusterTypeMofpi;
	}

	public void setClusterTypeMofpi(String clusterTypeMofpi) {
		this.clusterTypeMofpi = clusterTypeMofpi;
	}

	public String getDescriptionDpiit() {
		return descriptionDpiit;
	}

	public void setDescriptionDpiit(String descriptionDpiit) {
		this.descriptionDpiit = descriptionDpiit;
	}

	public String getDescriptionMofpi() {
		return descriptionMofpi;
	}

	public void setDescriptionMofpi(String descriptionMofpi) {
		this.descriptionMofpi = descriptionMofpi;
	}

	public String getImage1Dpiit() {
		return image1Dpiit;
	}

	public void setImage1Dpiit(String image1Dpiit) {
		this.image1Dpiit = image1Dpiit;
	}

	public String getImage2Dpiit() {
		return image2Dpiit;
	}

	public void setImage2Dpiit(String image2Dpiit) {
		this.image2Dpiit = image2Dpiit;
	}

	public String getImage3Dpiit() {
		return image3Dpiit;
	}

	public void setImage3Dpiit(String image3Dpiit) {
		this.image3Dpiit = image3Dpiit;
	}

	public String getImage1Mofpi() {
		return image1Mofpi;
	}

	public void setImage1Mofpi(String image1Mofpi) {
		this.image1Mofpi = image1Mofpi;
	}

	public String getImage2Mofpi() {
		return image2Mofpi;
	}

	public void setImage2Mofpi(String image2Mofpi) {
		this.image2Mofpi = image2Mofpi;
	}

	public String getImage3Mofpi() {
		return image3Mofpi;
	}

	public void setImage3Mofpi(String image3Mofpi) {
		this.image3Mofpi = image3Mofpi;
	}

	
	




}

	