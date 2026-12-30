package org.yearup.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.User;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;


@DataJpaTest
@Sql(scripts = "classpath:test-insert-data.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
public class UserRepositoryTest {
    @Autowired
    private UserRepository userRepository;

    @Test
    void findByUsername_shouldReturn_user() {
        String username = "user";

        User actual = userRepository.findByUsername(username);

        assertNotNull(actual, "Because user exists in the database.");
    }

    @Test
    void findByUsername_NotRegistered_ReturnsNull() {
        String username = "test";

        User actual = userRepository.findByUsername(username);

        assertNull(actual, "Because user does not exist in the database.");
    }
}
