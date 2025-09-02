package com.veritel.test_services.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.Instant;
import java.util.Map;

@RestController
public class HealthController {

  private final HealthService health;

  public HealthController(HealthService health) {
    this.health = health;
  }

  // Simple probe used by UIs/monitors
  @GetMapping({"/api/health", "/healthz"})
  public Map<String, Object> health() {
    return Map.of(
      "status", "ok",
      "time", Instant.now().toString(),
      "checks", health.checks()   // includes DB connectivity
    );
  }
}

