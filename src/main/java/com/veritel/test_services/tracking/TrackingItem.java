package com.veritel.test_services.tracking;

public class TrackingItem {
    public String type;       // "ticket" | "sim-order" | "mnp" | "recharge"
    public String ref;        // ticket_number | sim_id | request_number | transaction_id
    public String status;     // open/processing/submitted/success/...
    public String created_at; // ISO-8601 string (UTC)
}
