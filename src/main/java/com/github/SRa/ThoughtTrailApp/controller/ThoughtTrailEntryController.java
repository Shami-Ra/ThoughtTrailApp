package com.github.SRa.ThoughtTrailApp.controller;

import com.github.SRa.ThoughtTrailApp.entity.ThoughtTrailEntry;
import com.github.SRa.ThoughtTrailApp.service.ThoughtTrailEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
@RestController
@RequestMapping("/thought-trail")
public class ThoughtTrailEntryController {
@Autowired
    private ThoughtTrailEntryService  thoughtTrailEntryService;
    @GetMapping
   public List<ThoughtTrailEntry> getAll()
    {
        return thoughtTrailEntryService.getAll();
    }
    @PostMapping
    public boolean createEntry(@RequestBody ThoughtTrailEntry entry)
    {
        thoughtTrailEntryService.createEntry(entry);
        return true;
    }

    @GetMapping("id/{userId}")
    public boolean getEntryById(@PathVariable ObjectId userId)
    {
        thoughtTrailEntryService.getById(userId);
        return true;
    }


    @DeleteMapping("id/{userId}")
    public boolean deleteEntryById(@PathVariable ObjectId userId)
    {
        thoughtTrailEntryService.deleteById(userId);
        return true;
    }
    @PutMapping("id/{userId}")
    public boolean updateEntryId(@PathVariable String userId, @RequestBody ThoughtTrailEntry entry)
    {
      thoughtTrailEntryService.editEntry(userId, entry);
      return true;
    }
}
