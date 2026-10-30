package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowAgent;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.SettlementDesk;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SettlementDeskRepository extends JpaRepository<SettlementDesk, UUID> {
    @Query("select sd from SettlementDesk sd where  not exists  " +
            "(select ea from EscrowAgent ea where ea.settlementDesk = sd ) order by sd.deskNumber")
    List<SettlementDesk> findFreeDesk();
    
    Optional<SettlementDesk> findByDeskNumber(int deskNumber);


}
