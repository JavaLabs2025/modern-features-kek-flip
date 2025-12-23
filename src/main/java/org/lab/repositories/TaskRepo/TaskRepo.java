package org.lab.repositories.TaskRepo;

import java.util.List;
import java.util.Optional;

import org.lab.dto.TaskDTO;
import org.lab.model.TaskModel.Task;
import org.lab.model.UserModel.User;

public interface TaskRepo {
    Task saveTask(TaskDTO taskDTO);

    List<Task> getUserTasks(User user);

    Optional<Task> getTaskById(String id);
}
