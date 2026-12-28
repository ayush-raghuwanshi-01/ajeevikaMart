package com.mapit.sup.srlmOnWheels.entity;



import jakarta.persistence.*;

@Entity
@Table(name = "tbl_service_provider_samagra")
public class ServiceProviderSamagra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_provider_id", referencedColumnName = "id")
    private ServiceProvider serviceProvider;

    @Column(name = "samagra_id", length = 50)
    private String samagraId;

    @Column(name = "familyid", length = 50)
    private String familyid;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "middle_name", length = 100)
    private String middleName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(name = "gender", length = 20)
    private String gender;

    @Column(name = "dob", length = 20)
    private String dob;

    @Column(name = "email_id", length = 150)
    private String emailId;

    @Column(name = "permanent_home_address", columnDefinition = "TEXT")
    private String permanentHomeAddress;

    @Column(name = "permanent_district_name", length = 100)
    private String permanentDistrictName;

    @Column(name = "permanent_pincode", length = 10)
    private String permanentPincode;

    @Column(name = "permanent_state_name", length = 100)
    private String permanentStateName;

    @Column(name = "education", length = 100)
    private String education;

    @Column(name = "is_resident")
    private Boolean isResident;

    @Column(name = "ekyc_status", length = 50)
    private String ekycStatus;

    // Constructors

    public ServiceProviderSamagra() {
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }



    public ServiceProvider getServiceProvider() {
		return serviceProvider;
	}

	public void setServiceProvider(ServiceProvider serviceProvider) {
		this.serviceProvider = serviceProvider;
	}

	public String getSamagraId() {
        return samagraId;
    }

    public void setSamagraId(String samagraId) {
        this.samagraId = samagraId;
    }

    public String getFamilyid() {
        return familyid;
    }

    public void setFamilyid(String familyid) {
        this.familyid = familyid;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPermanentHomeAddress() {
        return permanentHomeAddress;
    }

    public void setPermanentHomeAddress(String permanentHomeAddress) {
        this.permanentHomeAddress = permanentHomeAddress;
    }

    public String getPermanentDistrictName() {
        return permanentDistrictName;
    }

    public void setPermanentDistrictName(String permanentDistrictName) {
        this.permanentDistrictName = permanentDistrictName;
    }

    public String getPermanentPincode() {
        return permanentPincode;
    }

    public void setPermanentPincode(String permanentPincode) {
        this.permanentPincode = permanentPincode;
    }

    public String getPermanentStateName() {
        return permanentStateName;
    }

    public void setPermanentStateName(String permanentStateName) {
        this.permanentStateName = permanentStateName;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public Boolean getIsResident() {
        return isResident;
    }

    public void setIsResident(Boolean isResident) {
        this.isResident = isResident;
    }

    public String getEkycStatus() {
        return ekycStatus;
    }

    public void setEkycStatus(String ekycStatus) {
        this.ekycStatus = ekycStatus;
    }
}