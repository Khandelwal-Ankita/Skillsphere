package com.skillsphere.skillexchange;



import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import javax.sql.DataSource;
import java.sql.Connection;

@Component
public class DbTestRunner implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        try (Connection conn = dataSource.getConnection()) {
            System.out.println("Connected to DB: " + conn.getMetaData().getURL());
        } catch (Exception e) {
            System.err.println(" DB connection failed: " + e.getMessage());
        }
    }
}

