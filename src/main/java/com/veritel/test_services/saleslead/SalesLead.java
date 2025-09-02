package com.veritel.test_services.saleslead;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(
  name = "sales_leads",
  uniqueConstraints = @UniqueConstraint(name = "uq_lead_ref", columnNames = "ref_number"),
  indexes = {
    @Index(name = "idx_sl_email", columnList = "email"),
    @Index(name = "idx_sl_status", columnList = "status")
  }
)
public class SalesLead {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "ref_number", nullable = false, length = 32)
  private String refNumber;                 // e.g. SL-20250901-AB12

  @Column(name = "source", nullable = false, length = 40)
  private String source;                    // talk-sales | request-demo | get-quote | consult-expert

  @Column(name = "name", nullable = false, length = 150)
  private String name;

  @Column(name = "email", nullable = false, length = 200)
  private String email;

  @Column(name = "phone", length = 50)
  private String phone;

  @Column(name = "need", length = 120)
  private String need;

  @Column(name = "message", columnDefinition = "TEXT")
  private String message;

  @Column(name = "from_page", length = 100)
  private String fromPage;

  @Column(name = "status", nullable = false, length = 30)
  private String status = "new";

  @Column(name = "created_at", columnDefinition = "timestamp default current_timestamp", insertable = false, updatable = false)
  private Timestamp createdAt;

  // getters/setters
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getRefNumber() { return refNumber; }
  public void setRefNumber(String refNumber) { this.refNumber = refNumber; }

  public String getSource() { return source; }
  public void setSource(String source) { this.source = source; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }

  public String getNeed() { return need; }
  public void setNeed(String need) { this.need = need; }

  public String getMessage() { return message; }
  public void setMessage(String message) { this.message = message; }

  public String getFromPage() { return fromPage; }
  public void setFromPage(String fromPage) { this.fromPage = fromPage; }

  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }

  public Timestamp getCreatedAt() { return createdAt; }
  public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
