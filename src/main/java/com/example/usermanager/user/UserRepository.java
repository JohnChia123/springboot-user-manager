package com.example.usermanager.user;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    private final Map<Long, User> users = new HashMap<>();
    private long nextId = 1;

    public User save(String username, String nickname) {
        User user = new User(nextId, username, nickname);
        users.put(nextId, user);
        nextId++;
        return user;
    }

    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    public User findById(long id) {
        return users.get(id);
    }

    public boolean existsById(long id) {
        return users.containsKey(id);
    }

    public User updateNickname(long id, String nickname) {
        User user = users.get(id);

        if (user == null) {
            return null;
        }

        user.setNickname(nickname);
        return user;
    }

    public boolean deleteById(long id) {
        if (!users.containsKey(id)) {
            return false;
        }

        users.remove(id);
        return true;
    }
}