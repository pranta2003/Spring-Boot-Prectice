package com.comminuty.myfirstproject.service;

import com.comminuty.myfirstproject.entity.JournalEntry;
import com.comminuty.myfirstproject.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;


@Component
public class JournalEntryServices {


       @Autowired
       private JournalEntryRepository journalEntryRepository;
       public void saveEntry(JournalEntry JournalEntry){
           //JournalEntryRepository.save(com.comminuty.myfirstproject.entity.JournalEntry)
           journalEntryRepository.save(JournalEntry);

       }

       public List<JournalEntry> getall(){
           return journalEntryRepository.findAll();
       }

    public Optional<JournalEntry> findById(ObjectId id){
        return journalEntryRepository.findById(id);
    }

    public void deleteById(ObjectId id){
        journalEntryRepository.deleteById(id);
    }
}
