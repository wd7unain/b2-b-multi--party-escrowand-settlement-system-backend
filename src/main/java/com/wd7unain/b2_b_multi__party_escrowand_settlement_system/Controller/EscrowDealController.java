package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Controller;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.DealStatus;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowDeal;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service.EscrowDealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/escrow-deals")
public class EscrowDealController {
    @Autowired
    private EscrowDealService escrowDealService;

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody EscrowDeal escrowDeal) {
        return new ResponseEntity<>(escrowDealService.save(escrowDeal), HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<?> findAll() {
        return new ResponseEntity<>(escrowDealService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable UUID id) {
        if (escrowDealService.findById(id).isPresent())
            return new ResponseEntity<>(escrowDealService.findById(id), HttpStatus.OK);
        else
            return new ResponseEntity<>("The escrow deal with that id does not exist", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable UUID id, @RequestBody EscrowDeal escrowDeal) {
        String returnedMessage = escrowDealService.update(id, escrowDeal);
        if (returnedMessage.equals("Escrow deal updated successfully"))
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        else
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        String returnedMessage = escrowDealService.delete(id);
        if (returnedMessage.equals("Escrow deal deleted successfully"))
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
        else
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
    }

    @GetMapping("/by-status")
    public ResponseEntity<List<EscrowDeal>> getByStatus(@RequestParam DealStatus status) {
        return new ResponseEntity<>(escrowDealService.getByStatus(status), HttpStatus.OK);
    } // return 400 BAD REQUEST wehn the status is invalid! | figured: spring tried to convert the invalid to enum
    // and right then it throw methodtypemismach exception all this happen before calling the method

    @GetMapping("/between")
    public ResponseEntity<List<EscrowDeal>> getBetweenDates(@RequestParam String start, @RequestParam String end) {
        return new ResponseEntity<>(escrowDealService.getBetweenDates(LocalDate.parse(start), LocalDate.parse(end)), HttpStatus.OK);
    }
}