package org.lab.repositories.ProjectRepo;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.lab.dto.ProjectDTO;
import org.lab.model.ProjectModel.Project;

public class InMemoryProjectRepo implements ProjectRepo {
    private final Map<UUID, Project> store = new HashMap<>();

    @Override
    public Project save(ProjectDTO projectDTO) {
        var uuid = UUID.randomUUID();
        var project = new Project(uuid.toString(), projectDTO.name(), projectDTO.manager());
        store.put(uuid, project);
        return project;
    }

}
