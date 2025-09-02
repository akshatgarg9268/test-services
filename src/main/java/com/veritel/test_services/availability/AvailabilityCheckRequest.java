package com.veritel.test_services.availability;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class AvailabilityCheckRequest {
  @NotBlank(message = "pincode is required")
  @Pattern(regexp="^\\d{6}$", message="pincode must be exactly 6 digits")
  @JsonProperty("pincode")
  private String pincode;

  @JsonProperty("address")
  private String address;

  @JsonProperty("service")
  private String service = "broadband";

  @Email(message="email must be valid")
  @JsonProperty("email")
  private String email;

  @JsonProperty("msisdn")
  private String msisdn;

  public String getPincode() { return pincode; }
  public void setPincode(String pincode) { this.pincode = pincode; }

  public String getAddress() { return address; }
  public void setAddress(String address) { this.address = address; }

  public String getService() { return service; }
  public void setService(String service) { this.service = service; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getMsisdn() { return msisdn; }
  public void setMsisdn(String msisdn) { this.msisdn = msisdn; }
}
