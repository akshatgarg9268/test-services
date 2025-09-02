package com.veritel.test_services.simorders;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;

public class SimOrderRequest {

    @JsonProperty("sim_type")
    @NotBlank(message = "sim_type is required")
    public String sim_type; // "physical" | "esim" | "prepaid" | "postpaid" (UI options)

    @JsonProperty("full_name")
    @NotBlank(message = "full_name is required")
    public String full_name;

    @JsonProperty("email")
    @Email(message = "email must be valid")
    public String email;

    @JsonProperty("aadhaar")
    @Size(min = 12, max = 12, message = "aadhaar must be 12 digits")
    public String aadhaar;

    @JsonProperty("dob")
    public String dob; // "YYYY-MM-DD" (optional)

    @JsonProperty("address_line1")
    @NotBlank(message = "address_line1 is required")
    public String address_line1;

    @JsonProperty("city")
    public String city;

    @JsonProperty("state")
    public String state;

    @JsonProperty("postal_code")
    public String postal_code;

    @JsonProperty("plan_id")
    public String plan_id; // optional selected plan

    // Optional: allow passing msisdn if you already reserved one
    @JsonProperty("msisdn")
    public String msisdn;
}

