package org.lab.repositories.ProjectRepo;

import java.util.List;
import java.util.Optional;

import org.lab.dto.ProjectDTO;
import org.lab.model.ProjectModel.Project;
import org.lab.model.UserModel.User;

public interface ProjectRepo {
    Project save(ProjectDTO projectDTO);

    Optional<Project> getProjectById(String id);

    List<Project> getUserProjects(User user);
}
