package com.comminuty.myfirstproject.controller;


import com.comminuty.myfirstproject.entity.JournalEntry;
import com.comminuty.myfirstproject.service.JournalEntryServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HealthCheck {

    @Autowired
    JournalEntryServices journalEntryServices;

    @GetMapping("/health-check")
    public String healthCheck() {
        return "ok";
    }

}
