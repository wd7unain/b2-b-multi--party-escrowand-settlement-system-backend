package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.DealStatus;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowDeal;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.EscrowDealRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EscrowDealService {
    @Autowired
    private EscrowDealRepository escrowDealRepo;

    public String save(EscrowDeal escrowDeal){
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
            existEscrowDeal.setStatus(newEscrowDeal.getStatus());
            existEscrowDeal.setSellerName(newEscrowDeal.getSellerName());
            existEscrowDeal.setAmount(newEscrowDeal.getAmount());
            escrowDealRepo.save(existEscrowDeal);
            return "Escrow deal updated successfully";
        }
        return "The escrow deal with that id does not exist";
    }

    public String delete (UUID id){
        if (escrowDealRepo.existsById(id)) {
            escrowDealRepo.deleteById(id);
            return "Escrow deal deleted successfully";
        }
        else
            return "The escrow deal with that id does not exist";
    }

    public List<EscrowDeal> getByStatus(DealStatus status){
        return escrowDealRepo.findByStatusOrderByDealDateAsc(status);
    }

    public List<EscrowDeal> getBetweenDates(LocalDate start, LocalDate end){
        return escrowDealRepo.findByDealDateBetweenOrderByDealDateAsc(start,end);
    }
}
