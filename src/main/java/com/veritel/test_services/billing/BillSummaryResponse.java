package com.veritel.test_services.billing;

public class BillSummaryResponse {
    public double plan_charges;
    public double additional_usage; // maps from usage_charges
    public double gst;              // maps from tax_amount (18% in your model)
    public double total;            // maps from total_amount
    public String due_date;         // e.g., "Aug 30, 2025"
}
