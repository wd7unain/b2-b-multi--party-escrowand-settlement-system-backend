package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Buyer;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.BuyerRepository;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.EscrowAgentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BuyerService {
    @Autowired
    private BuyerRepository buyerRepo;

    public static final String BUYER_NOT_EXIST = "The buyer with that id does not exist";
    public String save(Buyer buyer){
        buyerRepo.save(buyer);
        return "Buyer saved successfully";
    }

    public List<Buyer> findAll(){
        return buyerRepo.findAll();
    }

    public Optional<Buyer> findById(UUID id){
        return buyerRepo.findById(id);
    }

    public String update (UUID id , Buyer newBuyer){
        Buyer existBuyer = buyerRepo.findById(id).orElse(null);
        if (existBuyer!= null) {
            existBuyer.setCompanyName(newBuyer.getCompanyName());
            existBuyer.setContactPerson(newBuyer.getContactPerson());
            existBuyer.setTinNumber(newBuyer.getTinNumber());
            existBuyer.setEmail(newBuyer.getEmail());
            buyerRepo.save(existBuyer);
            return "Buyer updated successfully";
        }
            return BUYER_NOT_EXIST;
    }

    public String delete (UUID id){
        if (buyerRepo.existsById(id)) {
            buyerRepo.deleteById(id);
            return "Buyer deleted successfully";
        }
        else
            return BUYER_NOT_EXIST;
    }

    public List<Buyer>findByCompanyName(String companyName){
        return buyerRepo.findByCompanyNameIgnoreCaseOrderByContactPersonAsc(companyName);
    }

    public List<Buyer> getAgentBuyers(UUID id){
            return buyerRepo.findAgentBuyers(id);
    }
}
