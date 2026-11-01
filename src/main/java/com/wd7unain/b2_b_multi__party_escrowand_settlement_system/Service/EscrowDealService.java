package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.DealStatus;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowDeal;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.EscrowDealRepository;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.PayoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EscrowDealService {
    @Autowired
    private EscrowDealRepository escrowDealRepo;
    @Autowired
    private PayoutRepository payoutRepo ;

    public static final String notExistMessage ="The escrow deal with that id does not exist"; //404 not found
    public static final String pastMessage ="Escrow deal date cannot be in the past"; //400 bad req
    public static final String agentNotAvailable ="Escrow agent already settles a deal on that date"; //409 coflict

    public static final String HAS_PAYOUT ="That escrow deal has payouts, delete them first" ;

    public String save(EscrowDeal escrowDeal){
        if (escrowDeal.getDealDate().isBefore(LocalDate.now()))
            return pastMessage;

        if(escrowDealRepo.existsByEscrowAgentAndDealDateAndStatusNot(escrowDeal.getEscrowAgent(),escrowDeal.getDealDate() ,DealStatus.REFUNDED))
            return agentNotAvailable;

        escrowDeal.setStatus(DealStatus.INITIATED);
        escrowDealRepo.save(escrowDeal);
        return "Escrow deal saved successfully";
    }

    public List<EscrowDeal> findAll(){
        return escrowDealRepo.findAll();
    }

    public Optional<EscrowDeal> findById(UUID id){
        return escrowDealRepo.findById(id);
    }

    public String update (UUID id , EscrowDeal newEscrowDeal){
        EscrowDeal existEscrowDeal = escrowDealRepo.findById(id).orElse(null);
        if (existEscrowDeal!= null) {
            existEscrowDeal.setDealDate(newEscrowDeal.getDealDate());
            existEscrowDeal.setSellerName(newEscrowDeal.getSellerName());
            existEscrowDeal.setAmount(newEscrowDeal.getAmount());
            escrowDealRepo.save(existEscrowDeal);
            return "Escrow deal updated successfully";
        }
        return notExistMessage;
    }

    public String delete (UUID id){
        if (payoutRepo.existsByEscrowDeal_Id(id))
            return HAS_PAYOUT;
        if (escrowDealRepo.existsById(id)) {
            escrowDealRepo.deleteById(id);
            return "Escrow deal deleted successfully";
        }
        else
            return notExistMessage;
    }

    public List<EscrowDeal> getByStatus(DealStatus status){
        return escrowDealRepo.findByStatusOrderByDealDateAsc(status);
    }

    public List<EscrowDeal> getBetweenDates(LocalDate start, LocalDate end){
        return escrowDealRepo.findByDealDateBetweenOrderByDealDateAsc(start,end);
    }


    public static final String statusUpdateMessage ="Escrow deal status updated successfully"; //200

    public String updateStatus (UUID id , DealStatus newStatus){
        Optional<EscrowDeal> dealOpt =escrowDealRepo.findById(id);
        if (dealOpt.isEmpty())
            return notExistMessage;

        EscrowDeal deal = dealOpt.get();
        DealStatus currentStatus =deal.getStatus();
        String returnedMessage = "Cannot change status from "+currentStatus+" to "+ newStatus;

        if (currentStatus == DealStatus.SETTLED || currentStatus == DealStatus.REFUNDED)
            return returnedMessage;

        if (currentStatus == DealStatus.INITIATED &&!(newStatus == DealStatus.REFUNDED || newStatus == DealStatus.FUNDED))
            return  returnedMessage;

        if (currentStatus == DealStatus.FUNDED &&!(newStatus == DealStatus.SETTLED || newStatus == DealStatus.REFUNDED))
            return returnedMessage;

        deal.setStatus(newStatus);
        escrowDealRepo.save(deal);
        return statusUpdateMessage;
    }

    public List<Object[]> countDealsByStatus (){
        return escrowDealRepo.countDealsByStatus();
    }

    @Transactional
    public String updateAbsentAgentDeal(UUID id , LocalDate dealDate ){
        long updatedRow =escrowDealRepo.updateAbsentAgentDeals(id,dealDate,DealStatus.REFUNDED,DealStatus.SETTLED);
        return updatedRow +" escrow deals cancelled" ;
    }

    public Page<EscrowDeal> dealsPage(Pageable pageable){
        return  escrowDealRepo.findAll(pageable);
    }
}





