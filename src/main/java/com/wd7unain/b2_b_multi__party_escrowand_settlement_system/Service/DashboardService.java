package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DashboardService {
    @Autowired
    BuyerRepository buyerRepo ;
    @Autowired
    EscrowAgentRepository escrowAgentRepo ;
    @Autowired
    SettlementDeskRepository settlementDeskRepo ;
    @Autowired
    EscrowDealRepository escrowDealRepo ;
    @Autowired
    PayoutRepository payoutRepo ;

    public Map<String , Long> summary (){
        Map<String ,Long> dashboardMap = new LinkedHashMap<>();
        dashboardMap.put("buyers" , buyerRepo.count());
        dashboardMap.put("escrowAgents" , escrowAgentRepo.count());
        dashboardMap.put("freeSettlementDesks" , (long) settlementDeskRepo.findFreeDesk().size());
        dashboardMap.put("dealsToday" , escrowDealRepo.countByDealDate(LocalDate.now()));
        dashboardMap.put("payouts" , payoutRepo.count());

        return dashboardMap ;


    }
}
