package org.lab.repositories.UserRepo;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.lab.dto.UserDTO;
import org.lab.model.UserModel.User;

public class InMemoryUserRepo implements UserRepo {
    private final Map<UUID, User> store = new HashMap<>();

    @Override
    public User save(UserDTO userDTO) {
        var uuid = UUID.randomUUID();
        var user = new User(uuid.toString(), userDTO.email(), userDTO.name());
        store.put(uuid, user);
        return user;
    }

}
