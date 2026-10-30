package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Buyer;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowAgent;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.EscrowAgentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EscrowAgentService {
    @Autowired
    private EscrowAgentRepository escrowAgentRepo ;

    public String save(EscrowAgent escrowAgent){
        escrowAgentRepo.save(escrowAgent);
        return "Escrow agent saved successfully";
    }

    public List<EscrowAgent> findAll(){
        return escrowAgentRepo.findAll();
    }

    public Optional<EscrowAgent> findById(UUID id){
        return escrowAgentRepo.findById(id);
    }

    public String update (UUID id , EscrowAgent newEscrowAgent){
        EscrowAgent existEscrowAgent = escrowAgentRepo.findById(id).orElse(null);
        if (existEscrowAgent!= null) {
            existEscrowAgent.setFirstName(newEscrowAgent.getFirstName());
            existEscrowAgent.setLastName(newEscrowAgent.getLastName());
            existEscrowAgent.setEmail(newEscrowAgent.getEmail());
            escrowAgentRepo.save(existEscrowAgent);
            return "Escrow agent updated successfully";
        }
        return "The escrow agent with that id does not exist";
    }

    public String delete (UUID id){
        if (escrowAgentRepo.existsById(id)) {
            escrowAgentRepo.deleteById(id);
            return "Escrow agent deleted successfully";
        }
        else
            return "The escrow agent with that id does not exist";
    }

    public List<EscrowAgent> getByCurrency(String name){
        return escrowAgentRepo.findByCurrency(name);
    }

}
