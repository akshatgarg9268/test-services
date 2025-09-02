package com.veritel.test_services.businessinquiry;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.sql.Timestamp;

public class CreateBusinessInquiryRequest {
    @NotBlank public String contact_name;
    @NotBlank public String company_name;
    @NotBlank @Email public String contact_email;
    @NotBlank public String contact_phone;
    @NotBlank public String solution_interest;     // free text; we’ll normalize
    public String requirement_details;
    public String from_page;                       // optional
}