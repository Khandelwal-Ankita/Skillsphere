package com.skillsphere.skillexchange.dataloader;
import java.time.LocalDate;
import com.skillsphere.skillexchange.Entity.Exchanges;
import com.skillsphere.skillexchange.Entity.Requests;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.repository.ExchangesRepository;
import com.skillsphere.skillexchange.repository.RequestsRepository;
import com.skillsphere.skillexchange.repository.UsersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

//@Component
public class ExchangesDataLoader implements CommandLineRunner {

    private final ExchangesRepository exchangesRepository;
    private final RequestsRepository requestsRepository;
    private final UsersRepository usersRepository;

    public ExchangesDataLoader(ExchangesRepository exchangesRepository, RequestsRepository requestsRepository, UsersRepository usersRepository) {
        this.exchangesRepository = exchangesRepository;
        this.requestsRepository = requestsRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public void run(String... args) {
        Requests request = requestsRepository.findById(1L).orElse(null);
        Users provider = usersRepository.findById(2L).orElse(null);
        Users receiver = usersRepository.findById(1L).orElse(null);

        if (request == null || provider == null || receiver == null) {
            System.out.println("⚠ Missing foreign key: request/provider/receiver not found. Skipping exchange insert.");
            return;
        }

        Exchanges exchange = new Exchanges();
        exchange.setRequest(request);
        exchange.setProvider(provider);
        exchange.setReceiver(receiver);
        exchange.setStatus("active");


        exchange.setStartDate(LocalDate.now());
        System.out.println("✅ Exchange inserted successfully!");
    }
}

