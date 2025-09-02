package com.veritel.test_services.billing;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.Optional;

public interface BillRepository extends JpaRepository<Bill, Long> {

    // latest bill by most recent due date (or created/updated if you prefer)
    @Query("select b from Bill b where b.accountId = :accountId order by b.dueDate desc")
    Optional<Bill> findTopByAccountIdOrderByDueDateDesc(Long accountId);
}

