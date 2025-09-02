package com.veritel.test_services.simorders;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SimOrderResponse {
    @JsonProperty("sim_id")       public String sim_id;
    @JsonProperty("iccid")        public String iccid;
    @JsonProperty("full_name")    public String full_name;
    @JsonProperty("plan_id")      public String plan_id;
    @JsonProperty("sim_type")     public String sim_type;
    @JsonProperty("address_line1")public String address_line1;
    @JsonProperty("status")       public String status;      // "processing" for UI
    @JsonProperty("created_at")   public String created_at;  // ISO-8601
}
