package com.veritel.test_services.mnp;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;

public class MnpRequestDTO {

    @JsonProperty("msisdn")
    @NotBlank(message = "msisdn is required")
    @Pattern(
        regexp = "^(\\+91|91|0)?[6-9][0-9]{9}$",
        message = "msisdn must be an Indian mobile number"
    )
    public String msisdn;

    @JsonProperty("current_operator")
    @NotBlank(message = "current_operator is required")
    @Size(max = 100)
    public String current_operator;

    @JsonProperty("upc_code")
    @NotBlank(message = "upc_code is required")
    @Size(min = 8, max = 8, message = "upc_code must be 8 characters")
    @Pattern(regexp = "^[A-Za-z0-9]{8}$", message = "upc_code must be alphanumeric")
    public String upc_code;

    @JsonProperty("selected_plan_id")
    @NotBlank(message = "selected_plan_id is required")
    @Size(max = 20)
    public String selected_plan_id;

    // Minimal address (UI currently sends a single line)
    @JsonProperty("address_line1")
    @NotBlank(message = "address_line1 is required")
    public String address_line1;

    // Optional extras you may start capturing later (kept optional for now)
    @JsonProperty("city")
    @Size(max = 100)
    public String city;

    @JsonProperty("state")
    @Size(max = 100)
    public String state;

    @JsonProperty("postal_code")
    @Size(max = 10)
    public String postal_code;

    @JsonProperty("full_name")
    @Size(max = 255)
    public String full_name;
}
