package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.DealStatus;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowDeal;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Payout;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.EscrowDealRepository;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.PayoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PayoutService {
    @Autowired
    private PayoutRepository payoutRepo ;
    @Autowired
    private EscrowDealRepository escrowDealRepo ;

    public static final String ONLY_SETTLED="Payouts are only for SETTLED escrow deals";
    public static final String PAYOUT_NOT_EXIST = "The payout with that id does not exist";

    //E1
    public String save(Payout payout , UUID dealId){
        Optional<EscrowDeal> dealOpt = escrowDealRepo.findById(dealId);
        if (dealOpt.isEmpty())
            return EscrowDealService.notExistMessage;

        EscrowDeal deal = dealOpt.get();
        if (deal.getStatus() != DealStatus.SETTLED)
            return ONLY_SETTLED ;

        payout.setPaidDate(LocalDate.now());
        payout.setEscrowDeal(deal);
        payoutRepo.save(payout);
        return "Payout saved successfully";
    }

    //E2
    public List<Payout> getByBuyer(String tinNumber){
        return payoutRepo.findByBuyer(tinNumber);
    }

    //E3
    public String delete(UUID id){
        Optional<Payout> payoutOpt = payoutRepo.findById(id);
        if (payoutOpt.isEmpty())
            return PAYOUT_NOT_EXIST;
        Payout payout = payoutOpt.get();
        payoutRepo.delete(payout);
        return "Payout deleted successfully";
    }
}
