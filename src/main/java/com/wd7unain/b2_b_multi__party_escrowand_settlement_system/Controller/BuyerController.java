package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Controller;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Buyer;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.EscrowAgentRepository;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service.BuyerService;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service.EscrowAgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/buyers")
public class BuyerController {
    @Autowired
    private BuyerService buyerService ;
    @Autowired
    private EscrowAgentService escrowAgentService;

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Buyer buyer){
        return new ResponseEntity<>(buyerService.save(buyer) , HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<?> findAll(){
        return new ResponseEntity<>(buyerService.findAll(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable UUID id){
        if (buyerService.findById(id).isPresent())
            return new ResponseEntity<>(buyerService.findById(id),HttpStatus.OK);
        else
            return new ResponseEntity<>(BuyerService.BUYER_NOT_EXIST ,HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable UUID id , @RequestBody Buyer buyer){
        String returnedMessage =buyerService.update(id , buyer);
        if (returnedMessage.equals(BuyerService.BUYER_NOT_EXIST))
            return new ResponseEntity<>( returnedMessage,HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>( returnedMessage,HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id){
        String returnedMessage =buyerService.delete(id);
        if (returnedMessage.equals(BuyerService.BUYER_NOT_EXIST))
            return new ResponseEntity<>(returnedMessage,HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>( returnedMessage,HttpStatus.OK);
    }

    @GetMapping("/by-company-name")
    public ResponseEntity<List<Buyer>> findByCompanyName(@RequestParam String companyName){
        return new ResponseEntity<>(buyerService.findByCompanyName(companyName),HttpStatus.OK);
    }

    @GetMapping("/of-escrow-agent/{id}")
    public ResponseEntity<?> getAgentBuyer(@PathVariable UUID id){
        if(escrowAgentService.findById(id).isPresent())
            return new ResponseEntity<>(buyerService.getAgentBuyers(id),HttpStatus.OK);
        else
            return new ResponseEntity<>(EscrowAgentService.NOT_EXIST_MESSAGE,HttpStatus.NOT_FOUND);
    }
    
}
