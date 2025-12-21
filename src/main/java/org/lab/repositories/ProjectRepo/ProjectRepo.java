package org.lab.repositories.ProjectRepo;

import org.lab.dto.ProjectDTO;
import org.lab.model.ProjectModel.Project;

public interface ProjectRepo {
    Project save(ProjectDTO projectDTO);
}
