package com.github.SRa.ThoughtTrailApp.repository;

import com.github.SRa.ThoughtTrailApp.entity.ThoughtTrailEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ThoughtEntryRepository extends MongoRepository<ThoughtTrailEntry, ObjectId> {
}
