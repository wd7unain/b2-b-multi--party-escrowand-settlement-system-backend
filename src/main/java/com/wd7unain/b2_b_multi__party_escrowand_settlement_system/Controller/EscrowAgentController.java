package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Controller;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowAgent;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service.EscrowAgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/escrow-agents")
public class EscrowAgentController {
    @Autowired
    private EscrowAgentService escrowAgentService;
    
    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody EscrowAgent escrowAgent){
        return new ResponseEntity<>(escrowAgentService.save(escrowAgent) , HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<?> findAll(){
        return new ResponseEntity<>(escrowAgentService.findAll(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable UUID id){
        if (escrowAgentService.findById(id).isPresent())
            return new ResponseEntity<>(escrowAgentService.findById(id),HttpStatus.OK);
        else
            return new ResponseEntity<>("The escrow agent with that id does not exist" ,HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable UUID id , @RequestBody EscrowAgent escrowAgent){
        String returnedMessage =escrowAgentService.update(id , escrowAgent);
        if (returnedMessage.equals("Escrow agent updated successfully"))
            return new ResponseEntity<>( returnedMessage,HttpStatus.OK);
        else
            return new ResponseEntity<>( returnedMessage,HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id){
        String returnedMessage =escrowAgentService.delete(id);
        if (returnedMessage.equals("Escrow agent deleted successfully"))
            return new ResponseEntity<>(returnedMessage,HttpStatus.OK);
        else
            return new ResponseEntity<>( returnedMessage,HttpStatus.NOT_FOUND);
    }

    @GetMapping("/by-currency")
    public ResponseEntity<List<EscrowAgent>> getByCurrency(@RequestParam String name){
        return new ResponseEntity<>(escrowAgentService.getByCurrency(name),HttpStatus.OK);
    }

}
