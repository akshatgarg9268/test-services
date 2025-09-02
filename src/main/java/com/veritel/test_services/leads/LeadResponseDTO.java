package com.veritel.test_services.leads;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LeadResponseDTO {
    @JsonProperty("request_id")  public String request_id;
    @JsonProperty("ref_number")  public String ref_number;
    @JsonProperty("status")      public String status;
    @JsonProperty("created_at")  public String created_at;
}
