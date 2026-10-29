package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Controller;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Buyer;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service.BuyerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/buyers")
public class BuyerController {
    @Autowired
    private BuyerService buyerService ;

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
            return new ResponseEntity<>("The buyer with that id does not exist" ,HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable UUID id , @RequestBody Buyer buyer){
        String returnedMessage =buyerService.update(id , buyer);
        if (returnedMessage.equals("Buyer updated successfully"))
            return new ResponseEntity<>( returnedMessage,HttpStatus.OK);
        else
            return new ResponseEntity<>( returnedMessage,HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id){
        String returnedMessage =buyerService.delete(id);
        if (returnedMessage.equals("Buyer deleted successfully"))
            return new ResponseEntity<>(returnedMessage,HttpStatus.OK);
        else
            return new ResponseEntity<>( returnedMessage,HttpStatus.NOT_FOUND);
    }

    @GetMapping("/by-company")
    public ResponseEntity<List<Buyer>> findByCompanyName(@RequestParam String companyName){
        return new ResponseEntity<>(buyerService.findByCompanyName(companyName),HttpStatus.OK);
    }
    
}
