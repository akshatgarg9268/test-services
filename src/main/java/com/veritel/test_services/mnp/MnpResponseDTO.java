package com.veritel.test_services.mnp;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MnpResponseDTO {

    @JsonProperty("mnp_id")
    public String mnp_id;

    @JsonProperty("request_number")
    public String request_number;

    @JsonProperty("msisdn")
    public String msisdn;

    @JsonProperty("status")
    public String status;

    @JsonProperty("created_at")
    public String created_at;
}

