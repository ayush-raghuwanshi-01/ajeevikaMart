package com.mapit.sup.trade.entity;


import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "tbl_template")
public class Template {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "template_id_en", nullable = false, length = 50)
    private String templateIdEn;

    @Column(name = "message_text_en", nullable = false, length = 1000)
    private String messageTextEn;

    @Column(name = "subject_en", length = 255)
    private String subjectEn;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_date")
    private Date createdDate;

    @Column(name = "created_by")
    private Long createdBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "modified_date")
    private Date modifiedDate;

    @Column(name = "modified_by")
    private Long modifiedBy;

    @Column(name = "`key`", nullable = false, length = 255)
    private String templateKey;

    @Column(name = "message_text_hi", nullable = false, length = 2000)
    private String messageTextHi;

    @Column(name = "subject_hi", length = 300)
    private String subjectHi;

    @Column(name = "ip_address", length = 20)
    private String ipAddress;

    @Column(name = "template_id_hi", length = 60)
    private String templateIdHi;

    @Column(name = "status", nullable = false)
    private Integer status; // DB int, but fine. Logic uses status=1

    @Column(name = "whatsapp_template_id_en", length = 1000)
    private String whatsappTemplateIdEn;

    @Column(name = "whatsapp_template_id_hi", length = 1000)
    private String whatsappTemplateIdHi;

    @Column(name = "sms_message_text_en", length = 2000)
    private String smsMessageTextEn;

    @Column(name = "sms_message_text_hi", length = 2000)
    private String smsMessageTextHi;

    @Column(name = "whatsapp_message_text_en", length = 2000)
    private String whatsappMessageTextEn;

    @Column(name = "whatsapp_message_text_hi", length = 2000)
    private String whatsappMessageTextHi;

    // ===== getters/setters =====

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTemplateIdEn() { return templateIdEn; }
    public void setTemplateIdEn(String templateIdEn) { this.templateIdEn = templateIdEn; }

    public String getMessageTextEn() { return messageTextEn; }
    public void setMessageTextEn(String messageTextEn) { this.messageTextEn = messageTextEn; }

    public String getSubjectEn() { return subjectEn; }
    public void setSubjectEn(String subjectEn) { this.subjectEn = subjectEn; }

    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }

    public Long getCreatedBy() { return createdBy; }
    public void setCreatedBy(Long createdBy) { this.createdBy = createdBy; }

    public Date getModifiedDate() { return modifiedDate; }
    public void setModifiedDate(Date modifiedDate) { this.modifiedDate = modifiedDate; }

    public Long getModifiedBy() { return modifiedBy; }
    public void setModifiedBy(Long modifiedBy) { this.modifiedBy = modifiedBy; }

    public String getTemplateKey() { return templateKey; }
    public void setTemplateKey(String templateKey) { this.templateKey = templateKey; }

    public String getMessageTextHi() { return messageTextHi; }
    public void setMessageTextHi(String messageTextHi) { this.messageTextHi = messageTextHi; }

    public String getSubjectHi() { return subjectHi; }
    public void setSubjectHi(String subjectHi) { this.subjectHi = subjectHi; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getTemplateIdHi() { return templateIdHi; }
    public void setTemplateIdHi(String templateIdHi) { this.templateIdHi = templateIdHi; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public String getWhatsappTemplateIdEn() { return whatsappTemplateIdEn; }
    public void setWhatsappTemplateIdEn(String whatsappTemplateIdEn) { this.whatsappTemplateIdEn = whatsappTemplateIdEn; }

    public String getWhatsappTemplateIdHi() { return whatsappTemplateIdHi; }
    public void setWhatsappTemplateIdHi(String whatsappTemplateIdHi) { this.whatsappTemplateIdHi = whatsappTemplateIdHi; }

    public String getSmsMessageTextEn() { return smsMessageTextEn; }
    public void setSmsMessageTextEn(String smsMessageTextEn) { this.smsMessageTextEn = smsMessageTextEn; }

    public String getSmsMessageTextHi() { return smsMessageTextHi; }
    public void setSmsMessageTextHi(String smsMessageTextHi) { this.smsMessageTextHi = smsMessageTextHi; }

    public String getWhatsappMessageTextEn() { return whatsappMessageTextEn; }
    public void setWhatsappMessageTextEn(String whatsappMessageTextEn) { this.whatsappMessageTextEn = whatsappMessageTextEn; }

    public String getWhatsappMessageTextHi() { return whatsappMessageTextHi; }
    public void setWhatsappMessageTextHi(String whatsappMessageTextHi) { this.whatsappMessageTextHi = whatsappMessageTextHi; }
}

