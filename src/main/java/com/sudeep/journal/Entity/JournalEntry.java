package com.sudeep.journal.Entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

// This is a POJO Class
//@Document   =>  If we leave it default like this, then it will consider the class name as the collection name
@Document(collection = "journal_entries")  // Here, we are explicitly mentioning collection name to be journal_entries and hence this will be followed
@Data
@NoArgsConstructor
public class JournalEntry {
    @Id
    private ObjectId id;
    @NonNull
    private String title;
    private LocalDateTime date;
    private String content;
}
