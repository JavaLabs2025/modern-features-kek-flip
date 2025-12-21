package org.lab.repositories.UserRepo;

import org.lab.dto.UserDTO;
import org.lab.model.UserModel.User;

public interface UserRepo {
    User save(UserDTO userDTO);
}
