package com.fsad.skill14.repository;

import com.fsad.skill14.model.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserRepository {

    private final ConcurrentHashMap<Long, User> usersById = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> idByUsername = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public UserRepository() {
        save(new User(null, "student1", "student1@example.com", "password123", "Student One"));
    }

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idGenerator.incrementAndGet());
        }
        usersById.put(user.getId(), user);
        idByUsername.put(user.getUsername().toLowerCase(), user.getId());
        return user;
    }

    public Optional<User> findByUsername(String username) {
        Long id = idByUsername.get(username.toLowerCase());
        return id == null ? Optional.empty() : Optional.ofNullable(usersById.get(id));
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(usersById.get(id));
    }
}
