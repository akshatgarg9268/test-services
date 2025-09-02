package com.veritel.test_services.support;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SupportTicketResponse {
    @JsonProperty("ticket_number")
    public String ticket_number;

    @JsonProperty("status")
    public String status;

    @JsonProperty("created_at")
    public String created_at;
}
