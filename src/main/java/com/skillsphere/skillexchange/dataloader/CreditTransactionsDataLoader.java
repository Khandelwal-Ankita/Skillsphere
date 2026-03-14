package com.skillsphere.skillexchange.dataloader;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import com.skillsphere.skillexchange.Entity.CreditTransactions;
import com.skillsphere.skillexchange.Entity.Exchanges;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.repository.CreditTransactionsRepository;
import com.skillsphere.skillexchange.repository.ExchangesRepository;
import com.skillsphere.skillexchange.repository.UsersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class CreditTransactionsDataLoader implements CommandLineRunner {

    private final CreditTransactionsRepository creditRepo;
    private final UsersRepository usersRepository;
    private final ExchangesRepository exchangesRepository;

    public CreditTransactionsDataLoader(CreditTransactionsRepository creditRepo, UsersRepository usersRepository, ExchangesRepository exchangesRepository) {
        this.creditRepo = creditRepo;
        this.usersRepository = usersRepository;
        this.exchangesRepository = exchangesRepository;
    }

    @Override
    public void run(String... args) {
        Users user = usersRepository.findById(1L).orElse(null);
        Exchanges exchange = exchangesRepository.findById(1L).orElse(null);

        if (user == null || exchange == null) {
            System.out.println("⚠ Missing foreign key: user or exchange not found. Skipping credit transaction insert.");
            return;
        }

        CreditTransactions tx = new CreditTransactions();
        tx.setUser(user);
        tx.setExchange(exchange);
        tx.setAmount(BigDecimal.valueOf(50));
        tx.setType("earn");
        tx.setTimestamp(LocalDateTime.now());
        creditRepo.save(tx);
        System.out.println("✅ Credit Transaction inserted successfully!");
    }
}
