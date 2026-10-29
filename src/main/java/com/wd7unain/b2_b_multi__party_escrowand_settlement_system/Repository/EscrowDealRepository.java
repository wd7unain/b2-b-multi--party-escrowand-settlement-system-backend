package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowDeal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EscrowDealRepository extends JpaRepository<EscrowDeal, UUID> {
}
