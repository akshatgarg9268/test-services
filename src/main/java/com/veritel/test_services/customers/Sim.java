package com.veritel.test_services.customers;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "sims")
public class Sim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sim_id")
    private Long id;

    @Column(name = "iccid", nullable = false, unique = true, length = 20)
    private String iccid;

    @Column(name = "msisdn", nullable = false, unique = true, length = 15)
    private String msisdn;

    @Column(name = "account_id", nullable = false)
    private Long accountId;

    @Column(name = "sim_type", length = 20)
    private String simType; // physical|esim

    @Column(name = "sim_status", length = 20)
    private String simStatus; // inactive|active|...

    @Column(name = "current_plan_id", length = 20)
    private String currentPlanId;

    @Column(name = "plan_activated_at")
    private OffsetDateTime planActivatedAt;

    @Column(name = "plan_expires_at")
    private OffsetDateTime planExpiresAt;

    @Column(name = "delivery_address_id")
    private Long deliveryAddressId;

    @Column(name = "delivery_status", length = 20)
    private String deliveryStatus; // pending|dispatched|delivered|activated

    @Column(name = "activated_at")
    private OffsetDateTime activatedAt;

    @Column(name = "kyc_document_type")
    private String kycDocumentType;

    @Column(name = "kyc_document_number")
    private String kycDocumentNumber;

    @Column(name = "kyc_verified_at")
    private OffsetDateTime kycVerifiedAt;

    @Column(name = "created_at", insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private OffsetDateTime updatedAt;

    // getters/setters...
    public Long getId() { return id; }
    public String getIccid() { return iccid; }
    public void setIccid(String iccid) { this.iccid = iccid; }
    public String getMsisdn() { return msisdn; }
    public void setMsisdn(String msisdn) { this.msisdn = msisdn; }
    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }
    public String getSimType() { return simType; }
    public void setSimType(String simType) { this.simType = simType; }
    public String getSimStatus() { return simStatus; }
    public void setSimStatus(String simStatus) { this.simStatus = simStatus; }
    public String getCurrentPlanId() { return currentPlanId; }
    public void setCurrentPlanId(String currentPlanId) { this.currentPlanId = currentPlanId; }
    public OffsetDateTime getPlanActivatedAt() { return planActivatedAt; }
    public void setPlanActivatedAt(OffsetDateTime planActivatedAt) { this.planActivatedAt = planActivatedAt; }
    public OffsetDateTime getPlanExpiresAt() { return planExpiresAt; }
    public void setPlanExpiresAt(OffsetDateTime planExpiresAt) { this.planExpiresAt = planExpiresAt; }
    public Long getDeliveryAddressId() { return deliveryAddressId; }
    public void setDeliveryAddressId(Long deliveryAddressId) { this.deliveryAddressId = deliveryAddressId; }
    public String getDeliveryStatus() { return deliveryStatus; }
    public void setDeliveryStatus(String deliveryStatus) { this.deliveryStatus = deliveryStatus; }
    public OffsetDateTime getActivatedAt() { return activatedAt; }
    public void setActivatedAt(OffsetDateTime activatedAt) { this.activatedAt = activatedAt; }
    public String getKycDocumentType() { return kycDocumentType; }
    public void setKycDocumentType(String kycDocumentType) { this.kycDocumentType = kycDocumentType; }
    public String getKycDocumentNumber() { return kycDocumentNumber; }
    public void setKycDocumentNumber(String kycDocumentNumber) { this.kycDocumentNumber = kycDocumentNumber; }
    public OffsetDateTime getKycVerifiedAt() { return kycVerifiedAt; }
    public void setKycVerifiedAt(OffsetDateTime kycVerifiedAt) { this.kycVerifiedAt = kycVerifiedAt; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
}
