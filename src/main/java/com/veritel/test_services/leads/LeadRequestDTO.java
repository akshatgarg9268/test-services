package com.veritel.test_services.leads;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;

public class LeadRequestDTO {

    @JsonProperty("request_type")
    @NotBlank(message = "request_type is required")  // talk_to_sales | request_demo | talk_to_expert | get_quote
    public String request_type;

    @JsonProperty("full_name")
    @NotBlank(message = "full_name is required")
    public String full_name;

    @JsonProperty("email")
    @Email(message = "email must be valid")
    public String email;

    @JsonProperty("msisdn")
    public String msisdn;     // +91… (we'll normalize)

    @JsonProperty("company")
    public String company;

    @JsonProperty("topic")
    public String topic;      // product/interest

    @JsonProperty("message")
    public String message;

    @JsonProperty("seats")
    public Integer seats;

    @JsonProperty("budget_inr")
    public Double budget_inr;

    @JsonProperty("priority")
    public String priority;   // low|medium|high
}
