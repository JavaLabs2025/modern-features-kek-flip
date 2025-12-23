package org.lab.services;

import org.lab.model.MilestoneModel.Milestone;
import org.lab.model.ProjectModel.Project;
import org.lab.repositories.MilestoneRepo.MilestoneRepo;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class AccessControl {
    private final UserRepo userRepo;
    private final ProjectRepo projectRepo;
    private final MilestoneRepo milestoneRepo;

    public AccessControl(UserRepo userRepo, ProjectRepo projectRepo, MilestoneRepo milestoneRepo) {
        this.userRepo = userRepo;
        this.projectRepo = projectRepo;
        this.milestoneRepo = milestoneRepo;
    }

    public Project getProjectIfManager(String managerId, String projectId) {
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

    public Milestone getMilestoneIfManager(String managerId, String milestoneId) {
        var manager = userRepo.getUserById(managerId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + managerId));

        var projectMilestone = milestoneRepo.getMilestoneById(milestoneId)
                .map((milestone) -> milestone)
                .orElseThrow(() -> new IllegalArgumentException("no such milestone " + milestoneId));

        var project = projectMilestone.getProject();

        if (!project.getManager().equals(manager)) {
            throw new IllegalArgumentException("user " + managerId + " is not manager of project " + project.getId());
        }

        return projectMilestone;
    }
}
