package com.veritel.test_services.availability;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class AvailabilityCheckResponse {
  @JsonProperty("available")  private boolean available;
  @JsonProperty("service")    private String service;
  @JsonProperty("pincode")    private String pincode;
  @JsonProperty("city")       private String city;
  @JsonProperty("state")      private String state;
  @JsonProperty("status")     private String status;
  @JsonProperty("eta_weeks")  private Integer etaWeeks;   // renders as eta_weeks in JSON
  @JsonProperty("message")    private String message;
  @JsonProperty("plans")      private List<?> plans;
  @JsonProperty("ref_number") private String refNumber;

  public boolean isAvailable() { return available; }
  public void setAvailable(boolean available) { this.available = available; }
  public String getService() { return service; }
  public void setService(String service) { this.service = service; }
  public String getPincode() { return pincode; }
  public void setPincode(String pincode) { this.pincode = pincode; }
  public String getCity() { return city; }
  public void setCity(String city) { this.city = city; }
  public String getState() { return state; }
  public void setState(String state) { this.state = state; }
  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }
  public Integer getEtaWeeks() { return etaWeeks; }
  public void setEtaWeeks(Integer etaWeeks) { this.etaWeeks = etaWeeks; }
  public String getMessage() { return message; }
  public void setMessage(String message) { this.message = message; }
  public List<?> getPlans() { return plans; }
  public void setPlans(List<?> plans) { this.plans = plans; }
  public String getRefNumber() { return refNumber; }
  public void setRefNumber(String refNumber) { this.refNumber = refNumber; }
}
