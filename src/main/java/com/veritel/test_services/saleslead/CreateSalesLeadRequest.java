package com.veritel.test_services.saleslead;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.sql.Timestamp;

public class CreateSalesLeadRequest {
  @NotBlank public String source;    // talk-sales | request-demo | get-quote | consult-expert
  @NotBlank public String name;
  @NotBlank @Email public String email;
  public String phone;
  public String need;
  public String message;
  public String from_page;
}