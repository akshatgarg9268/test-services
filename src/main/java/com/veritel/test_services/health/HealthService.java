package com.veritel.test_services.health;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class HealthService {

  private final JdbcTemplate jdbc;

  public HealthService(JdbcTemplate jdbc) {
    this.jdbc = jdbc;
  }

  public Map<String, Object> checks() {
    Map<String, Object> r = new LinkedHashMap<>();
    r.put("app", Map.of("status", "up", "name", "test-services"));
    r.put("db", dbCheck());
    return r;
  }

  private Map<String, Object> dbCheck() {
    try {
      // Lightweight ping; if tables exist we also try a super cheap count
      Integer one = jdbc.queryForObject("SELECT 1", Integer.class);
      Map<String, Object> ok = new LinkedHashMap<>();
      ok.put("status", "up");
      ok.put("ping", one);
      // optional: include table presence hints (non-fatal if missing)
      ok.put("business_inquiries", tableExists("business_inquiries"));
      ok.put("sales_leads", tableExists("sales_leads"));
      ok.put("availability", tableExists("broadband_availability"));
      return ok;
    } catch (Exception e) {
      return Map.of("status", "down", "error", e.getClass().getSimpleName(), "message", e.getMessage());
    }
  }

  private boolean tableExists(String table) {
    try {
      jdbc.queryForObject("SELECT 1 FROM " + table + " LIMIT 1", Integer.class);
      return true;
    } catch (Exception ignore) {
      return false;
    }
  }
}

