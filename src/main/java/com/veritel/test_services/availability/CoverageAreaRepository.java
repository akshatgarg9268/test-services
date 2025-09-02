package com.veritel.test_services.availability;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CoverageAreaRepository extends JpaRepository<CoverageArea, Long> {
  Optional<CoverageArea> findByServiceAndPincode(String service, String pincode);
}
