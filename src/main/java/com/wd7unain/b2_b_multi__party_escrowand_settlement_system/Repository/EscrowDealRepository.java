package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.DealStatus;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowAgent;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowDeal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface EscrowDealRepository extends JpaRepository<EscrowDeal, UUID> {
    List<EscrowDeal> findByStatusOrderByDealDateAsc(DealStatus status);

    List<EscrowDeal> findByDealDateBetweenOrderByDealDateAsc(LocalDate start, LocalDate end);

    boolean existsByEscrowAgentAndDealDateAndStatusNot(EscrowAgent escrowAgent , LocalDate dealDate , DealStatus dealStatus);

}
