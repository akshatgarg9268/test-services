package com.veritel.test_services.businessinquiry;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.Year;

@Service
public class BusinessInquiryService {
    private final BusinessInquiryRepository repo;
    private static final SecureRandom RNG = new SecureRandom();

    public BusinessInquiryService(BusinessInquiryRepository repo) { this.repo = repo; }

    private String normalizeSolution(String s) {
        if (s == null) return "Other";
        String n = s.toLowerCase();
        if (n.contains("sd-wan")) return "SD-WAN/MPLS";
        if (n.contains("dedicated") || n.contains("dia")) return "Dedicated Internet";
        if (n.contains("telephony") || n.contains("sip")) return "Cloud Telephony & SIP";
        if (n.contains("iot") || n.contains("m2m")) return "IoT/M2M";
        if (n.contains("sase") || n.contains("security")) return "SASE & Security";
        if (n.contains("custom")) return "Custom SLAs";
        return "Other";
    }

    private String nextInquiryNumber() {
        // BIQYYYY-XXXX (unique, short, safe)
        String base = "BIQ" + Year.now().getValue() + "-";
        String candidate;
        do {
            int x = RNG.nextInt(10000); // 0000..9999
            candidate = base + String.format("%04d", x);
        } while (repo.existsByInquiryNumber(candidate));
        return candidate;
    }

    @Transactional
    public BusinessInquiryResponse create(CreateBusinessInquiryRequest r) {
        BusinessInquiry bi = new BusinessInquiry();
        bi.setInquiryNumber(nextInquiryNumber());
        bi.setCompanyName(r.company_name.trim());
        bi.setContactName(r.contact_name.trim());
        bi.setContactEmail(r.contact_email.trim());
        bi.setContactPhone(r.contact_phone.trim());
        bi.setSolutionInterest(normalizeSolution(r.solution_interest));
        bi.setRequirementDetails(r.requirement_details);
        bi.setInquiryStatus("new"); // default per schema
        BusinessInquiry saved = repo.save(bi);
        return new BusinessInquiryResponse(
                saved.getInquiryId(),
                saved.getInquiryNumber(),
                saved.getInquiryStatus(),
                saved.getCreatedAt()
        );
    }
}
