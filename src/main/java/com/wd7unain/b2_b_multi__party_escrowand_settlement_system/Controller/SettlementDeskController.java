package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Controller;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.DealStatus;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowDeal;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.SettlementDesk;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service.SettlementDeskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/settlement-desks")
public class SettlementDeskController {
    @Autowired
    private SettlementDeskService settlementDeskService;

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody SettlementDesk settlementDesk){
        return new ResponseEntity<>(settlementDeskService.save(settlementDesk) , HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<?> findAll(){
        return new ResponseEntity<>(settlementDeskService.findAll(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable UUID id){
        if (settlementDeskService.findById(id).isPresent())
            return new ResponseEntity<>(settlementDeskService.findById(id),HttpStatus.OK);
        else
            return new ResponseEntity<>("The settlement desk with that id does not exist" ,HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable UUID id , @RequestBody SettlementDesk settlementDesk){
        String returnedMessage =settlementDeskService.update(id , settlementDesk);
        if (returnedMessage.equals("Settlement desk updated successfully"))
            return new ResponseEntity<>( returnedMessage,HttpStatus.OK);
        else
            return new ResponseEntity<>( returnedMessage,HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id){
        String returnedMessage =settlementDeskService.delete(id);
        if (returnedMessage.equals("Settlement desk deleted successfully"))
            return new ResponseEntity<>(returnedMessage,HttpStatus.OK);
        else
            return new ResponseEntity<>( returnedMessage,HttpStatus.NOT_FOUND);
    }

    @GetMapping("/free")
    public ResponseEntity<List<SettlementDesk>> freeDesks(){
        return  new ResponseEntity<>(settlementDeskService.freeDesks(),HttpStatus.OK);
    }
}
