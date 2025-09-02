package com.veritel.test_services.businessinquiry;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.sql.Timestamp;

public class BusinessInquiryResponse {
    public Long inquiry_id;
    public String inquiry_number;
    public String status;
    public Timestamp created_at;

    public BusinessInquiryResponse(Long id, String num, String st, Timestamp ts) {
        this.inquiry_id = id; this.inquiry_number = num; this.status = st; this.created_at = ts;
    }
}