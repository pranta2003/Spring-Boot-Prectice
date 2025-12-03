package com.comminuty.myfirstproject.controller;


import com.comminuty.myfirstproject.entity.JournalEntry;
import com.comminuty.myfirstproject.service.JournalEntryServices;
//import org.apache.commons.collections.map.HashedMap;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerv2 {


    @Autowired
    private JournalEntryServices journalEntryServices;


    @GetMapping
    public List<JournalEntry> getAll() {
        return journalEntryServices.getall();

    }

    @PostMapping("j")
    public JournalEntry createentry(@RequestBody JournalEntry myentries) {

        myentries.setDate(LocalDateTime.now());
        journalEntryServices.saveEntry( myentries);
        return myentries;
    }

    @GetMapping("id/{myId}")
    public JournalEntry journalEntryGetById(@PathVariable ObjectId myId) {
        return journalEntryServices.findById(myId).orElse(null);
    }

    @DeleteMapping("id/{myId}")
    public boolean PathEntryDelete(@PathVariable ObjectId myId) {
        journalEntryServices.deleteById(myId);
        return true;
    }

    @PutMapping("id/{}")
    public JournalEntry UpdateValue(@PathVariable ObjectId myId, @RequestBody JournalEntry myentries) {

        journalEntryServices.saveEntry( myentries);
        return myentries;
    
    }
}