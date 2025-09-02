package com.veritel.test_services.leads;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "service_requests")
public class ServiceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "request_id")
    private Long id;

    @Column(name = "ref_number", nullable = false, unique = true, length = 20)
    private String refNumber;

    @Column(name = "request_type", nullable = false, length = 32)
    private String requestType; // talk_to_sales | request_demo | talk_to_expert | get_quote | other

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "email")
    private String email;

    @Column(name = "msisdn", length = 15)
    private String msisdn;

    @Column(name = "company")
    private String company;

    @Column(name = "topic")
    private String topic;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Column(name = "seats")
    private Integer seats;

    @Column(name = "budget_inr", precision = 12, scale = 2)
    private java.math.BigDecimal budgetInr;

    @Column(name = "priority", length = 16)
    private String priority; // low|medium|high

    @Column(name = "status", length = 32)
    private String status;   // new|contacted|...

    @Column(name = "source_page")
    private String sourcePage;

    @Column(name = "created_at", insertable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private OffsetDateTime updatedAt;

    // getters/setters...
    public Long getId() { return id; }
    public String getRefNumber() { return refNumber; }
    public void setRefNumber(String refNumber) { this.refNumber = refNumber; }
    public String getRequestType() { return requestType; }
    public void setRequestType(String requestType) { this.requestType = requestType; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMsisdn() { return msisdn; }
    public void setMsisdn(String msisdn) { this.msisdn = msisdn; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Integer getSeats() { return seats; }
    public void setSeats(Integer seats) { this.seats = seats; }
    public java.math.BigDecimal getBudgetInr() { return budgetInr; }
    public void setBudgetInr(java.math.BigDecimal budgetInr) { this.budgetInr = budgetInr; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getSourcePage() { return sourcePage; }
    public void setSourcePage(String sourcePage) { this.sourcePage = sourcePage; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public OffsetDateTime getUpdatedAt() { return updatedAt; }
}

