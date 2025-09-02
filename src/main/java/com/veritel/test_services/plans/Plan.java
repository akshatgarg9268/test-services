package com.veritel.test_services.plans;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "plans")
public class Plan {

    @Id
    @Column(name = "plan_id", length = 20)
    private String planId;

    @Column(name = "plan_name")
    private String planName;

    @Enumerated(EnumType.STRING)
    @Column(name = "plan_type")
    private PlanType planType;

    @Column(name = "plan_category")
    private String planCategory;

    private Double price;
    private String currency;

    @Column(name = "validity_days")
    private Integer validityDays;

    @Column(name = "data_quota_gb")
    private Double dataQuotaGb;

    @Enumerated(EnumType.STRING)
    @Column(name = "data_type")
    private DataType dataType;

    @Column(name = "data_speed_limit")
    private String dataSpeedLimit;

    @Column(name = "voice_minutes")
    private Integer voiceMinutes;

    @Enumerated(EnumType.STRING)
    @Column(name = "voice_type")
    private VoiceType voiceType;

    @Column(name = "sms_count")
    private Integer smsCount;

    @Enumerated(EnumType.STRING)
    @Column(name = "sms_type")
    private SmsType smsType;

    private String features;

    @Column(name = "network_type")
    private String networkType;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "is_popular")
    private Boolean isPopular;

    @Column(name = "is_best_value")
    private Boolean isBestValue;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "terms_conditions", columnDefinition = "TEXT")
    private String termsConditions;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // ---- ENUMS ----
    public enum PlanType { prepaid, postpaid, addon, roaming, broadband }
    public enum DataType { daily, total, unlimited }
    public enum VoiceType { limited, unlimited, local_only }
    public enum SmsType { daily, total }
    public enum Status { active, inactive, discontinued }

    // ---- Constructors ----
    public Plan() {}

    // ---- Getters & Setters ----
    public String getPlanId() { return planId; }
    public void setPlanId(String planId) { this.planId = planId; }

    public String getPlanName() { return planName; }
    public void setPlanName(String planName) { this.planName = planName; }

    public PlanType getPlanType() { return planType; }
    public void setPlanType(PlanType planType) { this.planType = planType; }

    public String getPlanCategory() { return planCategory; }
    public void setPlanCategory(String planCategory) { this.planCategory = planCategory; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public Integer getValidityDays() { return validityDays; }
    public void setValidityDays(Integer validityDays) { this.validityDays = validityDays; }

    public Double getDataQuotaGb() { return dataQuotaGb; }
    public void setDataQuotaGb(Double dataQuotaGb) { this.dataQuotaGb = dataQuotaGb; }

    public DataType getDataType() { return dataType; }
    public void setDataType(DataType dataType) { this.dataType = dataType; }

    public String getDataSpeedLimit() { return dataSpeedLimit; }
    public void setDataSpeedLimit(String dataSpeedLimit) { this.dataSpeedLimit = dataSpeedLimit; }

    public Integer getVoiceMinutes() { return voiceMinutes; }
    public void setVoiceMinutes(Integer voiceMinutes) { this.voiceMinutes = voiceMinutes; }

    public VoiceType getVoiceType() { return voiceType; }
    public void setVoiceType(VoiceType voiceType) { this.voiceType = voiceType; }

    public Integer getSmsCount() { return smsCount; }
    public void setSmsCount(Integer smsCount) { this.smsCount = smsCount; }

    public SmsType getSmsType() { return smsType; }
    public void setSmsType(SmsType smsType) { this.smsType = smsType; }

    public String getFeatures() { return features; }
    public void setFeatures(String features) { this.features = features; }

    public String getNetworkType() { return networkType; }
    public void setNetworkType(String networkType) { this.networkType = networkType; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public Boolean getIsPopular() { return isPopular; }
    public void setIsPopular(Boolean isPopular) { this.isPopular = isPopular; }

    public Boolean getIsBestValue() { return isBestValue; }
    public void setIsBestValue(Boolean isBestValue) { this.isBestValue = isBestValue; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTermsConditions() { return termsConditions; }
    public void setTermsConditions(String termsConditions) { this.termsConditions = termsConditions; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
