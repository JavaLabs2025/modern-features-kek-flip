package org.lab.services;

import org.lab.dto.ProjectDTO;
import org.lab.model.ProjectModel.Project;
import org.lab.model.ProjectModel.ProjectMember;
import org.lab.model.ProjectModel.ProjectRole;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class ProjectService {
    private final UserRepo userRepo;
    private final ProjectRepo projectRepo;

    public ProjectService(UserRepo userRepo, ProjectRepo projectRepo) {
        this.userRepo = userRepo;
        this.projectRepo = projectRepo;
    }

    private Project getProjectIfManager(String managerId, String projectId) {
        var manager = userRepo.getUserById(managerId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + managerId));

        var managerProject = projectRepo.getProjectById(projectId)
                .map((project) -> project)
                .orElseThrow(() -> new IllegalArgumentException("no such project " + projectId));

        if (!managerProject.getManager().equals(manager)) {
            throw new IllegalArgumentException("user " + managerId + " is not manager of project " + projectId);
        }

        return managerProject;
    }

    public Project createProject(String name, String managerUserId) {
        return userRepo.getUserById(managerUserId)
                .map((user) -> {
                    var projectManager = new ProjectMember(user, ProjectRole.MANAGER);
                    var projectDTO = new ProjectDTO(name, projectManager);
                    return projectRepo.save(projectDTO);
                })
                .orElseThrow(() -> new IllegalArgumentException("no such user " + managerUserId));
    }

    public Project updateLead(String managerId, String projectId, String leadId) {
        var project = getProjectIfManager(managerId, projectId);
        var leadUser = userRepo.getUserById(leadId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + leadId));

        var projectLead = new ProjectMember(leadUser, ProjectRole.LEAD);
        project.addMember(projectLead);
        project.setLead(projectLead);
        return project;
    }

    public Project addMember(String managerId, String projectId, String memberId, ProjectRole role) {
        var project = getProjectIfManager(managerId, projectId);
        var memberUser = userRepo.getUserById(memberId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + memberId));

        var projectLead = new ProjectMember(memberUser, role);
        project.addMember(projectLead);
        return project;
    }
}
