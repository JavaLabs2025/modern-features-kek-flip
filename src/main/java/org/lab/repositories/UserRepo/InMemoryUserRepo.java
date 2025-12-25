package org.lab.repositories.UserRepo;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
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

    @Override
    public Optional<User> getUserById(String id) {
        var uuid = UUID.fromString(id);
        var user = Optional.ofNullable(store.get(uuid));
        return user;
    }

}
