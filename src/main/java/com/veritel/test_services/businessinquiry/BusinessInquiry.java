package com.veritel.test_services.businessinquiry;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;

@Entity
@Table(name = "business_inquiries")
public class BusinessInquiry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "inquiry_id")
    private Long inquiryId;

    @Column(name = "inquiry_number", nullable = false, length = 20, unique = true)
    private String inquiryNumber;

    @Column(name = "business_id")
    private Long businessId; // nullable in schema

    @Column(name = "company_name", nullable = false, length = 255)
    private String companyName;

    @Column(name = "contact_name", nullable = false, length = 255)
    private String contactName;

    @Column(name = "contact_email", nullable = false, length = 255)
    private String contactEmail;

    @Column(name = "contact_phone", nullable = false, length = 20)
    private String contactPhone;

    // store as string (schema uses ENUM)
    @Column(name = "solution_interest", nullable = false, length = 100)
    private String solutionInterest;

    @Column(name = "requirement_details", columnDefinition = "TEXT")
    private String requirementDetails;

    // ------- optional columns present in your schema (kept nullable) -------
    @Column(name = "number_of_sites")             private Integer numberOfSites;
    @Column(name = "bandwidth_requirements")      private String bandwidthRequirements;
    @Column(name = "timeline_requirements")       private String timelineRequirements;
    @Column(name = "budget_range")                private String budgetRange;
    @Column(name = "decision_timeline")           private String decisionTimeline;
    @Column(name = "decision_maker_level")        private String decisionMakerLevel;
    @Column(name = "current_vendor")              private String currentVendor;
    @Column(name = "inquiry_status", nullable = false, length = 30)
    private String inquiryStatus = "new";
    @Column(name = "assigned_sales_rep")          private String assignedSalesRep;
    @Column(name = "follow_up_date")              private LocalDate followUpDate;
    @Column(name = "proposal_sent_at")            private Timestamp proposalSentAt;
    @Column(name = "quoted_amount")               private BigDecimal quotedAmount;
    @Column(name = "proposal_valid_until")        private LocalDate proposalValidUntil;
    @Column(name = "converted_to_customer")       private Boolean convertedToCustomer;
    @Column(name = "conversion_date")             private Timestamp conversionDate;
    @Column(name = "lost_reason")                 private String lostReason;
    @Column(name = "competitor_won")              private String competitorWon;

    @Column(name = "created_at", insertable = false, updatable = false)
    private Timestamp createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private Timestamp updatedAt;

    // getters & setters
    // ... (generate all)
    public Long getInquiryId() { return inquiryId; }
    public void setInquiryId(Long id) { this.inquiryId = id; }
    public String getInquiryNumber() { return inquiryNumber; }
    public void setInquiryNumber(String inquiryNumber) { this.inquiryNumber = inquiryNumber; }
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public String getContactName() { return contactName; }
    public void setContactName(String contactName) { this.contactName = contactName; }
    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    public String getSolutionInterest() { return solutionInterest; }
    public void setSolutionInterest(String solutionInterest) { this.solutionInterest = solutionInterest; }
    public String getRequirementDetails() { return requirementDetails; }
    public void setRequirementDetails(String requirementDetails) { this.requirementDetails = requirementDetails; }
    public String getInquiryStatus() { return inquiryStatus; }
    public void setInquiryStatus(String inquiryStatus) { this.inquiryStatus = inquiryStatus; }
    public Timestamp getCreatedAt() { return createdAt; }
    public Timestamp getUpdatedAt() { return updatedAt; }
    // add remaining getters/setters if you’ll use those fields
}
