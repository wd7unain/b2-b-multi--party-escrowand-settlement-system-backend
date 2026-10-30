package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Service;

import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain.Currency;
import com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Repository.CurrencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
public class CurrencyService {
    @Autowired
    private CurrencyRepository currencyRepo;

    public static final String NOT_EXIST_CURR_MESSAGE = "The currency with that id does not exist";

    public String save(Currency currency){
        currencyRepo.save(currency);
        return "Currency saved successfully";
    }

    public List<Currency> findAll(){
        return currencyRepo.findAll();
    }

    public Optional<Currency> findById(UUID id){
            return currencyRepo.findById(id);
    }

    public String update (UUID id,Currency newCurrency){
        Currency existingCurrency = currencyRepo.findById(id).orElse(null);
        if(existingCurrency!=null){
            existingCurrency.setName(newCurrency.getName());
            currencyRepo.save(existingCurrency);
            return "Currency updated successfully";
        }else {
            return NOT_EXIST_CURR_MESSAGE;
        }
    }

    public String delete(UUID id){
        if(currencyRepo.existsById(id)){
            currencyRepo.deleteById(id);
            return "Currency deleted successfully";
        }else {
            return NOT_EXIST_CURR_MESSAGE;
        }
    }

    public List<Currency> unused(){
        return currencyRepo.findUnusedCurrency();
    }
}
