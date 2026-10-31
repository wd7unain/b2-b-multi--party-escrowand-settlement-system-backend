package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Controller;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Payout;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service.EscrowDealService;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service.PayoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/payouts")
public class PayoutController {
    @Autowired
    private PayoutService payoutService ;

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Payout payout , @RequestParam UUID escrowDealId){
        String returnedMessage = payoutService.save(payout,escrowDealId);
        if (returnedMessage.equals(EscrowDealService.notExistMessage))
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);

        if (returnedMessage.equals(PayoutService.ONLY_SETTLED))
            return new ResponseEntity<>(returnedMessage, HttpStatus.BAD_REQUEST);

        return new ResponseEntity<>(returnedMessage, HttpStatus.CREATED);
    }

    @GetMapping("/buyers/{tinNumber}")
    public List<Payout> getByBuyer(@PathVariable String tinNumber){
        return payoutService.getByBuyer(tinNumber);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id){
        String returnedMessage = payoutService.delete(id);
        if(returnedMessage.equals(PayoutService.PAYOUT_NOT_EXIST))
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
    }
}
/*
{
    "partyName": "Seller",
    "reference": "BK-TRF-2026-0098",
    "amount":5000000
}
 */