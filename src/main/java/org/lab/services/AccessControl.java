package org.lab.services;

import org.lab.model.MilestoneModel.Milestone;
import org.lab.model.ProjectModel.Project;
import org.lab.model.ProjectModel.ProjectRole;
import org.lab.model.TaskModel.Task;
import org.lab.repositories.MilestoneRepo.MilestoneRepo;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.TaskRepo.TaskRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class AccessControl {
    private final UserRepo userRepo;
    private final ProjectRepo projectRepo;
    private final MilestoneRepo milestoneRepo;
    private final TaskRepo taskRepo;

    public AccessControl(UserRepo userRepo, ProjectRepo projectRepo, MilestoneRepo milestoneRepo, TaskRepo taskRepo) {
        this.userRepo = userRepo;
        this.projectRepo = projectRepo;
        this.milestoneRepo = milestoneRepo;
        this.taskRepo = taskRepo;
    }

    public Project getProjectIfHasAccess(String userId, String projectId) {
        var manager = userRepo.getUserById(userId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));

        var managerProject = projectRepo.getProjectById(projectId)
                .map((project) -> project)
                .orElseThrow(() -> new IllegalArgumentException("no such project " + projectId));

        if (!managerProject.getManager().equals(manager)) {
            throw new IllegalArgumentException("user " + userId + " is not manager of project " + projectId);
        }

        return managerProject;
    }

    public Milestone getMilestoneIfHasAccess(String userId, String milestoneId) {
        var manager = userRepo.getUserById(userId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));

        var projectMilestone = milestoneRepo.getMilestoneById(milestoneId)
                .map((milestone) -> milestone)
                .orElseThrow(() -> new IllegalArgumentException("no such milestone " + milestoneId));

        var project = projectMilestone.getProject();

        if (!project.getManager().equals(manager)) {
            throw new IllegalArgumentException("user " + userId + " is not manager of project " + project.getId());
        }

        return projectMilestone;
    }

    public Task getTaskForMembersUpdateIfHasAccess(String userId, String taskId) {
        var updater = userRepo.getUserById(userId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));

        var task = taskRepo.getTaskById(taskId).map((t) -> t)
                .orElseThrow(() -> new IllegalArgumentException("no such task " + taskId));

        var project = task.getMilestone().getProject();

        if (!project.getManager().equals(updater) && !project.getLead().equals(updater)) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not manager or lead of project " + project.getId());
        }

        return task;
    }

    public Task getTaskForStatusUpdateIfHasAccess(String userId, String taskId) {
        var updater = userRepo.getUserById(userId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));

        var task = taskRepo.getTaskById(taskId).map((t) -> t)
                .orElseThrow(() -> new IllegalArgumentException("no such task " + taskId));

        var project = task.getMilestone().getProject();

        var updaterProjectMember = project.getMembers().stream()
                .filter((projectMember) -> projectMember.user().equals(updater)).findFirst()
                .map((projectMember) -> projectMember)
                .orElseThrow(
                        () -> new IllegalArgumentException(
                                "no such user " + updater + " in project " + project.getId()));

        if (updaterProjectMember.role() != ProjectRole.DEV && updaterProjectMember.role() != ProjectRole.LEAD) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not dev of project " + project.getId());
        }

        return task;
    }
}
