package org.lab.repositories.TaskRepo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.lab.dto.TaskDTO;
import org.lab.model.TaskModel.Task;
import org.lab.model.UserModel.User;

public class InMemoryTaskRepo implements TaskRepo {
    private final Map<UUID, Task> store = new HashMap<>();

    @Override
    public Task saveTask(TaskDTO taskDTO) {
        var uuid = UUID.randomUUID();
        var task = new Task(uuid.toString(), taskDTO.milestone(), taskDTO.name(), taskDTO.description());
        store.put(uuid, task);
        return task;
    }

    @Override
    public List<Task> getUserTasks(User user) {
        return store.values().stream().filter((task) -> task.getAssignee().equals(user)).toList();
    }

    @Override
    public Optional<Task> getTaskById(String id) {
        var uuid = UUID.fromString(id);
        var task = Optional.ofNullable(store.get(uuid));
        return task;
    }
}
