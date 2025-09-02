package com.veritel.test_services.availability;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "coverage_areas")
@Access(AccessType.FIELD) // field access avoids duplicate mapping via getters
public class CoverageArea {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String service;
  private String pincode;
  private String city;
  private String state;
  private String status;

  @Column(name = "eta_weeks")
  private Integer etaWeeks;

  private String notes;

  @Column(name="last_updated", insertable=false, updatable=false)
  private OffsetDateTime lastUpdated;

  // getters
  public Long getId() { return id; }
  public String getService() { return service; }
  public String getPincode() { return pincode; }
  public String getCity() { return city; }
  public String getState() { return state; }
  public String getStatus() { return status; }
  public Integer getEtaWeeks() { return etaWeeks; }
  public String getNotes() { return notes; }
  public OffsetDateTime getLastUpdated() { return lastUpdated; }
}
