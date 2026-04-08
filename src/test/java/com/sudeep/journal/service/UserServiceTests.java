package com.sudeep.journal.service;

import com.sudeep.journal.Entity.User;
import com.sudeep.journal.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testFindByUserName() {

         //   assertEquals(4, 2+3);

        //    assertNotNull(userRepository.findByUserName("Sudeep"));
        //    assertTrue(5>3);

//        User user = userRepository.findByUserName("Sudeep");
//        assertTrue(!user.getJournalEntries().isEmpty());


    }

    @ParameterizedTest
    @ValueSource(strings = {             // Since the data we are providing is not a CSV, we can use the @ValueSource  annotation which works in a similar way but for the data other than CSV. Also, here, after the parentheses after the @ValueSource annotation, we have to mention the type of data we are passing followed by an "s". Ex : If data type is String, then we have to write it as strings. If the datatype is integer , we have to write it as ints
            "Sudeep",
            "Sinchu",
            "Shilpha"
    })
    public void testFindByParamUsername(String username) {
//        assertNotNull(userRepository.findByUserName(username));
        assertNotNull(userRepository.findByUserName(username), "Failed for : "+username);  // Suppose we want to check for which particular case it failed, we can use this second parameter of the Assertion methods
    }


    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,4,8",
            "3,2,5"
    })
    public void checkSum(int a, int b, int sum) {
        assertEquals(sum, a+b);
    }

}