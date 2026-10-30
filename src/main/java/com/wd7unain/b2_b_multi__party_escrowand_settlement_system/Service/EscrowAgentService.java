package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Buyer;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Currency;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowAgent;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.SettlementDesk;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.CurrencyRepository;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.EscrowAgentRepository;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.SettlementDeskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EscrowAgentService {
    @Autowired
    private EscrowAgentRepository escrowAgentRepo ;
    @Autowired
    private CurrencyRepository currencyRepo ;
    @Autowired
    private SettlementDeskRepository settlementDeskRepo;

    public static final String NOT_EXIST_MESSAGE ="The escrow agent with that id does not exist";
    public static final String CurrencyAdded = "Currency added to the escrow agent";
    public static final String TAKEN_DESK ="That settlement desk is taken by another escrow agent";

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
            existEscrowAgent.setSettlementDesk(newEscrowAgent.getSettlementDesk());
            escrowAgentRepo.save(existEscrowAgent);
            return "Escrow agent updated successfully";
        }
        return NOT_EXIST_MESSAGE;
    }

    public String delete (UUID id){
        if (escrowAgentRepo.existsById(id)) {
            escrowAgentRepo.deleteById(id);
            return "Escrow agent deleted successfully";
        }
        else
            return NOT_EXIST_MESSAGE;
    }

    public List<EscrowAgent> getByCurrency(String name){
        return escrowAgentRepo.findByCurrency(name);
    }

    public String addCurrency (UUID agentId , UUID currencyId){
        Optional<EscrowAgent> agentOpt = escrowAgentRepo.findById(agentId);
        if (agentOpt.isEmpty())
            return NOT_EXIST_MESSAGE;

        Optional<Currency> currencyOpt = currencyRepo.findById(currencyId);

        if(currencyOpt.isEmpty())
            return CurrencyService.NOT_EXIST_CURR_MESSAGE;

        EscrowAgent agent = agentOpt.get();
        Currency currency = currencyOpt.get();

        String alreadyExistMessage = "The escrow agent already has that currency";
        if (agent.getCurrencies().contains(currency))
            return alreadyExistMessage ;

        agent.getCurrencies().add(currency);
        escrowAgentRepo.save(agent);
        return CurrencyAdded;
    }

    public String moveAgent(UUID agentId , int deskNumber){
        Optional<EscrowAgent> agentOpt = escrowAgentRepo.findById(agentId);
        if (agentOpt.isEmpty())
            return NOT_EXIST_MESSAGE;

        Optional<SettlementDesk> deskOpt =settlementDeskRepo.findByDeskNumber(deskNumber);
        if (deskOpt.isEmpty())
            return SettlementDeskService.DESK_NOT_EXIST;

        if (escrowAgentRepo.existsBySettlementDesk_DeskNumber(deskNumber))
            return TAKEN_DESK;

        EscrowAgent agent = agentOpt.get();
        SettlementDesk desk=deskOpt.get();

        agent.setSettlementDesk(desk);
        escrowAgentRepo.save(agent);

        return "Settlement desk changed successfully";
    }
}
