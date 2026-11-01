package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Controller;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.DealStatus;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.EscrowDeal;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service.EscrowDealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
        String retunedMessage =escrowDealService.save(escrowDeal);
        if(retunedMessage.equals(EscrowDealService.pastMessage))
            return new ResponseEntity<>(retunedMessage,HttpStatus.BAD_REQUEST);

        if (retunedMessage.equals(EscrowDealService.agentNotAvailable))
            return new ResponseEntity<>(retunedMessage,HttpStatus.CONFLICT);

        return new ResponseEntity<>(retunedMessage, HttpStatus.CREATED);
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
            return new ResponseEntity<>(EscrowDealService.notExistMessage, HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable UUID id, @RequestBody EscrowDeal escrowDeal) {
        String returnedMessage = escrowDealService.update(id, escrowDeal);
        if (returnedMessage.equals(EscrowDealService.notExistMessage))
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id) {
        String returnedMessage = escrowDealService.delete(id);
        if (returnedMessage.equals(EscrowDealService.notExistMessage))
            return new ResponseEntity<>(returnedMessage, HttpStatus.NOT_FOUND);

        if (returnedMessage.equals(EscrowDealService.HAS_PAYOUT))
            return new ResponseEntity<>(returnedMessage, HttpStatus.CONFLICT);
        else
            return new ResponseEntity<>(returnedMessage, HttpStatus.OK);
    }

    @GetMapping("/by-status")
    public ResponseEntity<List<EscrowDeal>> getByStatus(@RequestParam DealStatus status) {
        return new ResponseEntity<>(escrowDealService.getByStatus(status), HttpStatus.OK);
    }
    // return 400 BAD REQUEST wehn the status is invalid! | figured: spring tried to convert the invalid to enum
    // and right then it throw methodtypemismach exception all this happen before calling the method

    @GetMapping("/between")
    public ResponseEntity<List<EscrowDeal>> getBetweenDates(@RequestParam String start, @RequestParam String end) {
        return new ResponseEntity<>(escrowDealService.getBetweenDates(LocalDate.parse(start), LocalDate.parse(end)), HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateStatus (@PathVariable UUID id , @RequestParam DealStatus status){
        String returnedMessage=escrowDealService.updateStatus(id,status);
        if (returnedMessage.equals(EscrowDealService.statusUpdateMessage))
            return new ResponseEntity<>(returnedMessage,HttpStatus.OK);

        if (returnedMessage.equals(EscrowDealService.notExistMessage))
            return new ResponseEntity<>(returnedMessage,HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(returnedMessage,HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/stats/by-status")
    public List<Object[]> countDeals(){
        return escrowDealService.countDealsByStatus();
    }

    @PatchMapping("/cancel-day")
    public String updateAbsentAgentDeals(@RequestParam UUID escrowAgentId , @RequestParam String date){
        LocalDate parsedDealDate =LocalDate.parse(date);
        return escrowDealService.updateAbsentAgentDeal(escrowAgentId,parsedDealDate);
    }

    @GetMapping("page")
    public Page<EscrowDeal> page (@RequestParam int page , @RequestParam int size ,  Sort sort){
        Pageable pageable = PageRequest.of(page,size,sort);
        return escrowDealService.dealsPage(pageable);
    }
}