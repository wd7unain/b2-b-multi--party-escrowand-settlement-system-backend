package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowAgent;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.SettlementDesk;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.SettlementDeskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SettlementDeskService {
   @Autowired
    private SettlementDeskRepository settlementDeskRepo;

   public String save(SettlementDesk settlementDesk){
       settlementDeskRepo.save(settlementDesk);
       return "Settlement desk saved successfully";
   }

   public List<SettlementDesk> findAll(){
       return settlementDeskRepo.findAll();
   }

   public Optional<SettlementDesk> findById(UUID id){
       return settlementDeskRepo.findById(id);
   }

   public String update (UUID id , SettlementDesk newSettlementDesk){
       SettlementDesk existSettlementDesk = settlementDeskRepo.findById(id).orElse(null);
       if (existSettlementDesk!= null) {
           existSettlementDesk.setDeskNumber(newSettlementDesk.getDeskNumber());
           existSettlementDesk.setName(newSettlementDesk.getName());
           settlementDeskRepo.save(existSettlementDesk);
           return "Settlement desk updated successfully";
       }
       return "The settlement desk with that id does not exist";
   }

   public String delete (UUID id){
       if (settlementDeskRepo.existsById(id)) {
           settlementDeskRepo.deleteById(id);
           return "Settlement desk deleted successfully";
       }
       else
           return "The settlement Desk with that id does not exist";
   }

   public List<SettlementDesk> freeDesks(){
       return settlementDeskRepo.findFreeDesk();
   }

}
