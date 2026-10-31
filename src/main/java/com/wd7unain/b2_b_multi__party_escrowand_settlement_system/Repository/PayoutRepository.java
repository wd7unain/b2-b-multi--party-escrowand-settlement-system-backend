package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowDeal;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Payout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PayoutRepository extends JpaRepository<Payout , UUID> {
    @Query("select p from Payout p where p.escrowDeal.buyer.tinNumber = :tinNumber order by p.paidDate desc ")
    List<Payout> findByBuyer(@Param("tinNumber") String tinNumber);

    boolean existsByEscrowDeal_Id(UUID escrowDealId);
}
