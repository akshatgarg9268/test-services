package com.veritel.test_services.recharges;

import com.veritel.test_services.recharges.PaymentMethod;

public class RechargeRequest {
    public String msisdn;          // required
    public String plan_id;         // required (keep key to match Flask/UI)
    public Double amount;          // optional → derive from plan if null
    public PaymentMethod payment_method; // required
    public String payment_ref;     // optional
    public String promo_code;      // optional
}

