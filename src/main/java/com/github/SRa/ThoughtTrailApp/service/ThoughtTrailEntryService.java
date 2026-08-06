package com.github.SRa.ThoughtTrailApp.service;

import com.github.SRa.ThoughtTrailApp.entity.ThoughtTrailEntry;
import com.github.SRa.ThoughtTrailApp.repository.ThoughtEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ThoughtTrailEntryService {
   @Autowired
    private ThoughtEntryRepository thoughtEntryRepository;

    public  List<ThoughtTrailEntry> getAll() {
        return thoughtEntryRepository.findAll();
    }

    public void createEntry(ThoughtTrailEntry entry) {
        entry.setDate(LocalDateTime.now());
        thoughtEntryRepository.save(entry);
    }

    public void editEntry(String userId, ThoughtTrailEntry entry) {
        thoughtEntryRepository.save(entry);
    }

    public void getById(ObjectId userId) {
        thoughtEntryRepository.findById(userId);
    }

    public void deleteById(ObjectId userId) {
        thoughtEntryRepository.deleteById(userId);

    }
}
