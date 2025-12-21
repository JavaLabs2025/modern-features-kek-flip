package org.lab.repositories.ProjectRepo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.lab.dto.ProjectDTO;
import org.lab.model.ProjectModel.Project;
import org.lab.model.UserModel.User;

public class InMemoryProjectRepo implements ProjectRepo {
    private final Map<UUID, Project> store = new HashMap<>();

    @Override
    public Project save(ProjectDTO projectDTO) {
        var uuid = UUID.randomUUID();
        var project = new Project(uuid.toString(), projectDTO.name(), projectDTO.manager());
        store.put(uuid, project);
        return project;
    }

    @Override
    public Optional<Project> getProjectById(String id) {
        var uuid = UUID.fromString(id);
        var project = Optional.ofNullable(store.get(uuid));
        return project;
    }

    @Override
    public List<Project> getUserProjects(User user) {
        return store.values().stream()
                .filter((project) -> project.getMembers().stream()
                        .anyMatch((projectMember) -> projectMember.user().equals(user)))
                .toList();
    }

}
