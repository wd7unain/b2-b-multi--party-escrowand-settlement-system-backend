package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Controller;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Currency;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service.CurrencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/currencies")
public class CurrencyController {
    @Autowired
    private CurrencyService currencyService;

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody Currency currency){
        String returnedMessage = currencyService.save(currency);
        return new ResponseEntity<>(returnedMessage , HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<?> findAll(){
        return new ResponseEntity<>(currencyService.findAll() , HttpStatus.OK) ;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable UUID id){
        if (currencyService.findById(id).isPresent())
            return new ResponseEntity<>(currencyService.findById(id),HttpStatus.OK);
        else
            return new ResponseEntity<>(CurrencyService.NOT_EXIST_CURR_MESSAGE,HttpStatus.NOT_FOUND);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable UUID id , @RequestBody Currency currency){
        String returnedMessage = currencyService.update(id,currency);
        if (returnedMessage.equals(CurrencyService.NOT_EXIST_CURR_MESSAGE))
            return new ResponseEntity<>(returnedMessage,HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(returnedMessage,HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id){
        String returnedMessage=currencyService.delete(id);
        if (returnedMessage.equals(CurrencyService.NOT_EXIST_CURR_MESSAGE))
            return new ResponseEntity<>(returnedMessage,HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(returnedMessage,HttpStatus.OK);
    }

    @GetMapping("/unused")
    public ResponseEntity<List<Currency>> unused(){
        return new ResponseEntity<>(currencyService.unused(),HttpStatus.OK);
    }
}
