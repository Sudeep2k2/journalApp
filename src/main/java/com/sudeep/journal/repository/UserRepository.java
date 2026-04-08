package com.sudeep.journal.repository;

import com.sudeep.journal.Entity.JournalEntry;
import com.sudeep.journal.Entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {

    User findByUserName(String userName);

    void deleteByUserName(String userName);

}