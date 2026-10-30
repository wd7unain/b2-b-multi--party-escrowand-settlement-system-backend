package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Buyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BuyerRepository extends JpaRepository<Buyer, UUID> {

    List<Buyer> findByCompanyNameIgnoreCaseOrderByContactPersonAsc(String companyName);

    @Query("select distinct d.buyer from EscrowDeal d where d.escrowAgent.id = :id")
    List<Buyer> findAgentBuyers(@Param("id") UUID id);
}
//test c4