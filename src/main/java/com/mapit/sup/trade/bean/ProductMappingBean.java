package com.mapit.sup.trade.bean;

import java.util.Date;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.bean.SrlmSHGMemberBean;
import com.mapit.sup.bean.SrlmShgBean;
import com.mapit.sup.trade.entity.ProductSupplierAttribute;
public class ProductMappingBean {


	private Long id;
	private String shgGroupCode;
	private String entityType;
	private String categoryId;
	private String subCategoryId;
	private String productId;
	private String categoryName;
	private String categoryNameHindi;
	private String productName;
	private String productNameHindi;
	private String hindiName;
	private String unitName;
	private String attribute1;
	private String attributeValue1;
	
	private String attribute2;
	private String attributeValue2;
	
	private String attribute3;
	private String attributeValue3;
	
	private String attribute4;
	private String attributeValue4;
	
	private String attribute5;
	private String attributeValue5;
	
	private String attribute6;
	private String attributeValue6;
	
	private String attribute7;
	private String attributeValue7;
	
	private String attribute8;
	private String attributeValue8;
	
	private String attribute9;
	private String attributeValue9;
	
	private String attribute10;
	private String attributeValue10;

	private String flipkartProductLink;
	private String amazonProductLink;
	private String otherEcommerceLink;
	
	private String productDescription;
	private String productMetaTag;
	private String productKeyWords;
	private String productMRP;
	private String productMSP;
	private String productUnit;
	private String availableQuantity;
	private SrlmShgBean shgBean;
	private MultipartFile productFile;
	private MultipartFile img1;
	private MultipartFile img2;
	private MultipartFile img3;
	private MultipartFile img4;
	private MultipartFile img5;
	private MultipartFile img6;
	
	private String imgStr1;
	private String imgStr2;
	private String imgStr3;
	private String imgStr4;
	private String imgStr5;
	private String imgStr6;
	private List<SrlmSHGMemberBean> listSrlmSHGMember;
	private List<ProductSupplierAttribute> productSupplierAttribute;
	private List<ProductSupplierAttribute> productSupplierAttributeEdit;
	private List<ProductSupplierAttributeBean> productSupplierAttributes;

	private String productCreators;
	private Long unitId;
	private String notificationMobileNo;
	
	private Boolean newArrival;
	private Date newArrivalFrom;
	private Date newArrivalTill;
	private String newArrivalFromStr;
	private String newArrivalTillStr;
	private MultipartFile newArrivalImg;
	private String newArrivalImgStr;
	
	
	
	private String groupName;
	
	
	
	public List<ProductSupplierAttributeBean> getProductSupplierAttributes() {
		return productSupplierAttributes;
	}
	public void setProductSupplierAttributes(List<ProductSupplierAttributeBean> productSupplierAttributes) {
		this.productSupplierAttributes = productSupplierAttributes;
	}
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getNewMobileNo() {
		return newMobileNo;
	}
	public void setNewMobileNo(String newMobileNo) {
		this.newMobileNo = newMobileNo;
	}
	private String mobileNo;
	private String newMobileNo;
	
	public String getShgGroupCode() {
		return shgGroupCode;
	}
	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}
	public String getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}
	public String getSubCategoryId() {
		return subCategoryId;
	}
	public void setSubCategoryId(String subCategoryId) {
		this.subCategoryId = subCategoryId;
	}
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getAttribute1() {
		return attribute1;
	}
	public void setAttribute1(String attribute1) {
		this.attribute1 = attribute1;
	}
	public String getAttributeValue1() {
		return attributeValue1;
	}
	public void setAttributeValue1(String attributeValue1) {
		this.attributeValue1 = attributeValue1;
	}
	public String getAttribute2() {
		return attribute2;
	}
	public void setAttribute2(String attribute2) {
		this.attribute2 = attribute2;
	}
	public String getAttributeValue2() {
		return attributeValue2;
	}
	public void setAttributeValue2(String attributeValue2) {
		this.attributeValue2 = attributeValue2;
	}
	public String getAttribute3() {
		return attribute3;
	}
	public void setAttribute3(String attribute3) {
		this.attribute3 = attribute3;
	}
	public String getAttributeValue3() {
		return attributeValue3;
	}
	public void setAttributeValue3(String attributeValue3) {
		this.attributeValue3 = attributeValue3;
	}
	public String getAttribute4() {
		return attribute4;
	}
	public void setAttribute4(String attribute4) {
		this.attribute4 = attribute4;
	}
	public String getAttributeValue4() {
		return attributeValue4;
	}
	public void setAttributeValue4(String attributeValue4) {
		this.attributeValue4 = attributeValue4;
	}
	public String getAttribute5() {
		return attribute5;
	}
	public void setAttribute5(String attribute5) {
		this.attribute5 = attribute5;
	}
	public String getAttributeValue5() {
		return attributeValue5;
	}
	public void setAttributeValue5(String attributeValue5) {
		this.attributeValue5 = attributeValue5;
	}
	public String getProductDescription() {
		return productDescription;
	}

	public String getFlipkartProductLink() {
		return flipkartProductLink;
	}

	public void setFlipkartProductLink(String flipkartProductLink) {
		this.flipkartProductLink = flipkartProductLink;
	}

	public String getAmazonProductLink() {
		return amazonProductLink;
	}

	public void setAmazonProductLink(String amazonProductLink) {
		this.amazonProductLink = amazonProductLink;
	}

	public String getOtherEcommerceLink() {
		return otherEcommerceLink;
	}

	public void setOtherEcommerceLink(String otherEcommerceLink) {
		this.otherEcommerceLink = otherEcommerceLink;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}
	public String getProductMetaTag() {
		return productMetaTag;
	}
	public void setProductMetaTag(String productMetaTag) {
		this.productMetaTag = productMetaTag;
	}
	public String getProductKeyWords() {
		return productKeyWords;
	}
	public void setProductKeyWords(String productKeyWords) {
		this.productKeyWords = productKeyWords;
	}
	
	public String getProductUnit() {
		return productUnit;
	}
	public void setProductUnit(String productUnit) {
		this.productUnit = productUnit;
	}
	public SrlmShgBean getShgBean() {
		return shgBean;
	}
	public void setShgBean(SrlmShgBean shgBean) {
		this.shgBean = shgBean;
	}
	public MultipartFile getProductFile() {
		return productFile;
	}
	public void setProductFile(MultipartFile productFile) {
		this.productFile = productFile;
	}
	public MultipartFile getImg1() {
		return img1;
	}
	public void setImg1(MultipartFile img1) {
		this.img1 = img1;
	}
	public MultipartFile getImg2() {
		return img2;
	}
	public void setImg2(MultipartFile img2) {
		this.img2 = img2;
	}
	public MultipartFile getImg3() {
		return img3;
	}
	public void setImg3(MultipartFile img3) {
		this.img3 = img3;
	}
	public MultipartFile getImg4() {
		return img4;
	}
	public void setImg4(MultipartFile img4) {
		this.img4 = img4;
	}
	public MultipartFile getImg5() {
		return img5;
	}
	public void setImg5(MultipartFile img5) {
		this.img5 = img5;
	}
	public MultipartFile getImg6() {
		return img6;
	}
	public void setImg6(MultipartFile img6) {
		this.img6 = img6;
	}
	public String getProductMRP() {
		return productMRP;
	}
	public void setProductMRP(String productMRP) {
		this.productMRP = productMRP;
	}
	public String getProductMSP() {
		return productMSP;
	}
	public void setProductMSP(String productMSP) {
		this.productMSP = productMSP;
	}
	public List<SrlmSHGMemberBean> getListSrlmSHGMember() {
		return listSrlmSHGMember;
	}
	public void setListSrlmSHGMember(List<SrlmSHGMemberBean> listSrlmSHGMember) {
		this.listSrlmSHGMember = listSrlmSHGMember;
	}
	public String getProductCreators() {
		return productCreators;
	}
	public void setProductCreators(String productCreators) {
		this.productCreators = productCreators;
	}
	public String getAttribute6() {
		return attribute6;
	}
	public void setAttribute6(String attribute6) {
		this.attribute6 = attribute6;
	}
	public String getAttributeValue6() {
		return attributeValue6;
	}
	public void setAttributeValue6(String attributeValue6) {
		this.attributeValue6 = attributeValue6;
	}
	public String getAttribute7() {
		return attribute7;
	}
	public void setAttribute7(String attribute7) {
		this.attribute7 = attribute7;
	}
	public String getAttributeValue7() {
		return attributeValue7;
	}
	public void setAttributeValue7(String attributeValue7) {
		this.attributeValue7 = attributeValue7;
	}
	public String getAttribute8() {
		return attribute8;
	}
	public void setAttribute8(String attribute8) {
		this.attribute8 = attribute8;
	}
	public String getAttributeValue8() {
		return attributeValue8;
	}
	public void setAttributeValue8(String attributeValue8) {
		this.attributeValue8 = attributeValue8;
	}
	public String getAttribute9() {
		return attribute9;
	}
	public void setAttribute9(String attribute9) {
		this.attribute9 = attribute9;
	}
	public String getAttributeValue9() {
		return attributeValue9;
	}
	public void setAttributeValue9(String attributeValue9) {
		this.attributeValue9 = attributeValue9;
	}
	public String getAttribute10() {
		return attribute10;
	}
	public void setAttribute10(String attribute10) {
		this.attribute10 = attribute10;
	}
	public String getAttributeValue10() {
		return attributeValue10;
	}
	public void setAttributeValue10(String attributeValue10) {
		this.attributeValue10 = attributeValue10;
	}
	public String getAvailableQuantity() {
		return availableQuantity;
	}
	public void setAvailableQuantity(String availableQuantity) {
		this.availableQuantity = availableQuantity;
	}
	public String getImgStr1() {
		return imgStr1;
	}
	public void setImgStr1(String imgStr1) {
		this.imgStr1 = imgStr1;
	}
	public String getImgStr2() {
		return imgStr2;
	}
	public void setImgStr2(String imgStr2) {
		this.imgStr2 = imgStr2;
	}
	public String getImgStr3() {
		return imgStr3;
	}
	public void setImgStr3(String imgStr3) {
		this.imgStr3 = imgStr3;
	}
	public String getImgStr4() {
		return imgStr4;
	}
	public void setImgStr4(String imgStr4) {
		this.imgStr4 = imgStr4;
	}
	public String getImgStr5() {
		return imgStr5;
	}
	public void setImgStr5(String imgStr5) {
		this.imgStr5 = imgStr5;
	}
	public String getImgStr6() {
		return imgStr6;
	}
	public void setImgStr6(String imgStr6) {
		this.imgStr6 = imgStr6;
	}
	public List<ProductSupplierAttribute> getProductSupplierAttribute() {
		return productSupplierAttribute;
	}
	public void setProductSupplierAttribute(List<ProductSupplierAttribute> productSupplierAttribute) {
		this.productSupplierAttribute = productSupplierAttribute;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public String getCategoryNameHindi() {
		return categoryNameHindi;
	}
	public void setCategoryNameHindi(String categoryNameHindi) {
		this.categoryNameHindi = categoryNameHindi;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getProductNameHindi() {
		return productNameHindi;
	}
	public void setProductNameHindi(String productNameHindi) {
		this.productNameHindi = productNameHindi;
	}
	public String getHindiName() {
		return hindiName;
	}
	public void setHindiName(String hindiName) {
		this.hindiName = hindiName;
	}
	public String getUnitName() {
		return unitName;
	}
	public void setUnitName(String unitName) {
		this.unitName = unitName;
	}
	public Long getUnitId() {
		return unitId;
	}
	public void setUnitId(Long unitId) {
		this.unitId = unitId;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public List<ProductSupplierAttribute> getProductSupplierAttributeEdit() {
		return productSupplierAttributeEdit;
	}
	public void setProductSupplierAttributeEdit(List<ProductSupplierAttribute> productSupplierAttributeEdit) {
		this.productSupplierAttributeEdit = productSupplierAttributeEdit;
	}
	public String getNotificationMobileNo() {
		return notificationMobileNo;
	}
	public void setNotificationMobileNo(String notificationMobileNo) {
		this.notificationMobileNo = notificationMobileNo;
	}
	public String getEntityType() {
		return entityType;
	}
	public void setEntityType(String entityType) {
		this.entityType = entityType;
	}

	public Boolean getNewArrival() {
		return newArrival;
	}
	public void setNewArrival(Boolean newArrival) {
		this.newArrival = newArrival;
	}
	public Date getNewArrivalFrom() {
		return newArrivalFrom;
	}
	public void setNewArrivalFrom(Date newArrivalFrom) {
		this.newArrivalFrom = newArrivalFrom;
	}
	public Date getNewArrivalTill() {
		return newArrivalTill;
	}
	public void setNewArrivalTill(Date newArrivalTill) {
		this.newArrivalTill = newArrivalTill;
	}
	public MultipartFile getNewArrivalImg() {
		return newArrivalImg;
	}
	public void setNewArrivalImg(MultipartFile newArrivalImg) {
		this.newArrivalImg = newArrivalImg;
	}
	public String getNewArrivalImgStr() {
		return newArrivalImgStr;
	}
	public void setNewArrivalImgStr(String newArrivalImgStr) {
		this.newArrivalImgStr = newArrivalImgStr;
	}
	public String getNewArrivalFromStr() {
		return newArrivalFromStr;
	}
	public void setNewArrivalFromStr(String newArrivalFromStr) {
		this.newArrivalFromStr = newArrivalFromStr;
	}
	public String getNewArrivalTillStr() {
		return newArrivalTillStr;
	}
	public void setNewArrivalTillStr(String newArrivalTillStr) {
		this.newArrivalTillStr = newArrivalTillStr;
	}
	
	
	

}
