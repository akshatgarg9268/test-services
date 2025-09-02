package com.veritel.test_services.saleslead;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.sql.Timestamp;

public class SalesLeadResponse {
	  public String ref_number;
	  public String status;
	  public Timestamp created_at;

	  public SalesLeadResponse(String ref, String status, Timestamp ts) {
	    this.ref_number = ref; this.status = status; this.created_at = ts;
	  }
	}