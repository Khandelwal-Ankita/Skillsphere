package com.skillsphere.skillexchange.dataloader;

import com.skillsphere.skillexchange.Entity.RequestStatus;
import com.skillsphere.skillexchange.Entity.Requests;
import com.skillsphere.skillexchange.Entity.Users;
import com.skillsphere.skillexchange.repository.RequestsRepository;
import com.skillsphere.skillexchange.repository.UsersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class RequestsDataLoader implements CommandLineRunner {

    private final RequestsRepository requestsRepository;
    private final UsersRepository usersRepository;

    public RequestsDataLoader(RequestsRepository requestsRepository, UsersRepository usersRepository) {
        this.requestsRepository = requestsRepository;
        this.usersRepository = usersRepository;
    }

    @Override
    public void run(String... args) {
        Users user = usersRepository.findById(1L).orElse(null);

        if (user == null) {
            System.out.println("⚠ Missing foreign key: user not found. Skipping request insert.");
            return;
        }

        Requests request = new Requests();
        request.setRequester(user);
        request.setTitle("Need Spring Boot help");
        request.setDescription("Looking for guidance to build Skill Exchange project");
        request.setStatus(RequestStatus.PENDING);

        requestsRepository.save(request);
        System.out.println("✅ Request inserted successfully!");
    }
}

