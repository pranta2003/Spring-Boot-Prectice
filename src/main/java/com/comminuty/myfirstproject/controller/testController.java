package com.comminuty.myfirstproject.controller;

import com.comminuty.myfirstproject.entity.JournalEntry;
import com.comminuty.myfirstproject.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/test")
public class testController {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @GetMapping
    public List<JournalEntry> findAll(){
        return journalEntryRepository.findAll();
    }

    @PostMapping
    public JournalEntry save(@RequestBody JournalEntry journalEntry) {
        return journalEntryRepository.save(journalEntry);
    }

    @DeleteMapping
    public void delete(@RequestBody JournalEntry journalEntry) {
        journalEntryRepository.delete(journalEntry);
    }

    @PutMapping
    public JournalEntry update(@RequestBody JournalEntry journalEntry) {
        return journalEntryRepository.save(journalEntry);
    }
}
