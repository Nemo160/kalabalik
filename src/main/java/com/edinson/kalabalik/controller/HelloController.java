package com.edinson.kalabalik.controller;

import com.edinson.kalabalik.dto.HelloResponse;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

// Shows that browser, API and database can reach each other. Delete it when there are real pages.
@RestController
@RequestMapping("/api/hello")
public class HelloController {

    private final JdbcClient jdbcClient;

    public HelloController(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @GetMapping
    public HelloResponse hello() {
        OffsetDateTime databaseTime = jdbcClient.sql("select now()").query(OffsetDateTime.class).single();
        return new HelloResponse("Hello from Kalabalik!", databaseTime);
    }
}
