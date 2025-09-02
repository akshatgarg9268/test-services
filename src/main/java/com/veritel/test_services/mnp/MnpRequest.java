package com.veritel.test_services.mnp;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "mnp_requests")
public class MnpRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mnp_id")
    private Long id;

    @Column(name = "request_number", nullable = false, unique = true, length = 20)
    private String requestNumber;

    @Column(name = "msisdn", nullable = false, length = 15)
    private String msisdn;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "current_operator", nullable = false, length = 100)
    private String currentOperator;

    @Column(name = "upc_code", nullable = false, length = 8)
    private String upcCode;

    @Column(name = "selected_plan_id", nullable = false, length = 20)
    private String selectedPlanId;

    @Column(name = "delivery_address_id", nullable = false)
    private Long deliveryAddressId;

    @Column(name = "status", nullable = false, length = 20)
    private String status = "submitted";

    @Column(name = "rejection_reason")
    private String rejectionReason;

    @Column(name = "submitted_at", insertable = false, updatable = false)
    private OffsetDateTime submittedAt;

    @Column(name = "validated_at")
    private OffsetDateTime validatedAt;

    @Column(name = "approved_at")
    private OffsetDateTime approvedAt;

    @Column(name = "completed_at")
    private OffsetDateTime completedAt;

    @Column(name = "new_sim_id")
    private Long newSimId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRequestNumber() {
		return requestNumber;
	}

	public void setRequestNumber(String requestNumber) {
		this.requestNumber = requestNumber;
	}

	public String getMsisdn() {
		return msisdn;
	}

	public void setMsisdn(String msisdn) {
		this.msisdn = msisdn;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getCurrentOperator() {
		return currentOperator;
	}

	public void setCurrentOperator(String currentOperator) {
		this.currentOperator = currentOperator;
	}

	public String getUpcCode() {
		return upcCode;
	}

	public void setUpcCode(String upcCode) {
		this.upcCode = upcCode;
	}

	public String getSelectedPlanId() {
		return selectedPlanId;
	}

	public void setSelectedPlanId(String selectedPlanId) {
		this.selectedPlanId = selectedPlanId;
	}

	public Long getDeliveryAddressId() {
		return deliveryAddressId;
	}

	public void setDeliveryAddressId(Long deliveryAddressId) {
		this.deliveryAddressId = deliveryAddressId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRejectionReason() {
		return rejectionReason;
	}

	public void setRejectionReason(String rejectionReason) {
		this.rejectionReason = rejectionReason;
	}

	public OffsetDateTime getSubmittedAt() {
		return submittedAt;
	}

	public void setSubmittedAt(OffsetDateTime submittedAt) {
		this.submittedAt = submittedAt;
	}

	public OffsetDateTime getValidatedAt() {
		return validatedAt;
	}

	public void setValidatedAt(OffsetDateTime validatedAt) {
		this.validatedAt = validatedAt;
	}

	public OffsetDateTime getApprovedAt() {
		return approvedAt;
	}

	public void setApprovedAt(OffsetDateTime approvedAt) {
		this.approvedAt = approvedAt;
	}

	public OffsetDateTime getCompletedAt() {
		return completedAt;
	}

	public void setCompletedAt(OffsetDateTime completedAt) {
		this.completedAt = completedAt;
	}

	public Long getNewSimId() {
		return newSimId;
	}

	public void setNewSimId(Long newSimId) {
		this.newSimId = newSimId;
	}

    // getters/setters ...
}
