package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowAgent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface EscrowAgentRepository extends JpaRepository<EscrowAgent, UUID> {
    @Query("select a from EscrowAgent a join a.currencies c where lower(c.name) = lower (:name)")
    List<EscrowAgent> findByCurrency(@Param("name") String currency);

    boolean existsBySettlementDesk_DeskNumber(int settlementDeskDeskNumber);
}
