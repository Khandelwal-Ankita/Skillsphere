package com.skillsphere.skillexchange.controller;

import com.skillsphere.skillexchange.Entity.CreditTransactions;
import com.skillsphere.skillexchange.dto.CreditTransactionDTO;
import com.skillsphere.skillexchange.service.CreditTransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/credits")
public class CreditTransactionController {

    private final CreditTransactionService service;

    public CreditTransactionController(CreditTransactionService service) {
        this.service = service;
    }

    @PostMapping
    public CreditTransactions create(@RequestBody CreditTransactionDTO dto) {
        return service.createTransaction(dto);
    }
    @GetMapping("/user/{id}/balance")
    public long getBalance(@PathVariable Long id) {
        return service.getBalanceForUser(id);
    }
    @GetMapping("/user/{id}/history")
    public List<CreditTransactions> getHistory(@PathVariable Long id) {
        return service.getHistoryByUser(id);
    }


}
