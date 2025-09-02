package com.veritel.test_services.availability;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "availability_requests")
@Access(AccessType.FIELD)
public class AvailabilityRequest {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "request_id")
  private Long requestId;

  @Column(name = "ref_number")
  private String refNumber;

  private String service;
  private String pincode;
  private String address;
  private String msisdn;
  private String email;
  private String status;

  @Column(name="created_at", insertable=false, updatable=false)
  private OffsetDateTime createdAt;

  // setters only (we only write from service)
  public void setRefNumber(String refNumber) { this.refNumber = refNumber; }
  public void setService(String service) { this.service = service; }
  public void setPincode(String pincode) { this.pincode = pincode; }
  public void setAddress(String address) { this.address = address; }
  public void setMsisdn(String msisdn) { this.msisdn = msisdn; }
  public void setEmail(String email) { this.email = email; }
  public void setStatus(String status) { this.status = status; }
}
