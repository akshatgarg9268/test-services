package com.veritel.test_services.support;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SupportTicketRequest {

    @JsonProperty("msisdn")
    @NotBlank(message = "msisdn is required")
    public String msisdn;

    @JsonProperty("category")
    @NotBlank(message = "category is required")
    public String category; // network, billing, recharge, etc.

    @JsonProperty("priority")
    @NotBlank(message = "priority is required")
    public String priority; // low, medium, high

    @JsonProperty("subject")
    @NotBlank(message = "subject is required")
    @Size(max = 255)
    public String subject;

    @JsonProperty("description")
    @NotBlank(message = "description is required")
    public String description;
}
