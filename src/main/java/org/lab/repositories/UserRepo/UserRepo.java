package org.lab.repositories.UserRepo;

import java.util.Optional;

import org.lab.dto.UserDTO;
import org.lab.model.UserModel.User;

public interface UserRepo {
    User save(UserDTO userDTO);

    Optional<User> getUserById(String id);
}
