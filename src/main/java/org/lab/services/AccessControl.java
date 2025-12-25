package org.lab.services;

import org.lab.model.BugReport.BugReport;
import org.lab.model.MilestoneModel.Milestone;
import org.lab.model.ProjectModel.Project;
import org.lab.model.ProjectModel.ProjectRole;
import org.lab.model.TaskModel.Task;
import org.lab.repositories.BugReportRepo.BugReportRepo;
import org.lab.repositories.MilestoneRepo.MilestoneRepo;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.TaskRepo.TaskRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class AccessControl {
    private final UserRepo userRepo;
    private final ProjectRepo projectRepo;
    private final MilestoneRepo milestoneRepo;
    private final TaskRepo taskRepo;
    private final BugReportRepo bugReportRepo;

    public AccessControl(UserRepo userRepo, ProjectRepo projectRepo, MilestoneRepo milestoneRepo, TaskRepo taskRepo,
            BugReportRepo bugReportRepo) {
        this.userRepo = userRepo;
        this.projectRepo = projectRepo;
        this.milestoneRepo = milestoneRepo;
        this.taskRepo = taskRepo;
        this.bugReportRepo = bugReportRepo;
    }

    public Project getProjectForAddBugReportIfHasAccess(String userId, String projectId) {
        var tester = userRepo.getUserById(userId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));

        var projectToReport = projectRepo.getProjectById(projectId)
                .map((project) -> project)
                .orElseThrow(() -> new IllegalArgumentException("no such project " + projectId));

        var testerProjectMember = projectToReport.getMembers().stream()
                .filter((projectMember) -> projectMember.user().equals(tester)).findFirst()
                .map((projectMember) -> projectMember)
                .orElseThrow(
                        () -> new IllegalArgumentException(
                                "no such user " + tester + " in project "
                                        + projectToReport.getId()));

        if (testerProjectMember.role() != ProjectRole.TESTER && testerProjectMember.role() != ProjectRole.DEV) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not tester or dev of project " + projectId);
        }

        return projectToReport;
    }

    public Project getProjectForUpdateLeadIfHasAccess(String userId, String projectId) {
        var manager = userRepo.getUserById(userId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));

        var managerProject = projectRepo.getProjectById(projectId)
                .map((project) -> project)
                .orElseThrow(() -> new IllegalArgumentException("no such project " + projectId));

        if (!managerProject.getManager().user().equals(manager)) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not manager of project " + projectId);
        }

        return managerProject;
    }

    public Project getProjectForAddMemberIfHasAccess(String userId, String projectId) {
        var manager = userRepo.getUserById(userId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));

        var managerProject = projectRepo.getProjectById(projectId)
                .map((project) -> project)
                .orElseThrow(() -> new IllegalArgumentException("no such project " + projectId));

        if (!managerProject.getManager().user().equals(manager)) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not manager of project " + projectId);
        }

        return managerProject;
    }

    public Project getProjectForCreateMilestoneIfHasAccess(String userId, String projectId) {
        var manager = userRepo.getUserById(userId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));

        var managerProject = projectRepo.getProjectById(projectId)
                .map((project) -> project)
                .orElseThrow(() -> new IllegalArgumentException("no such project " + projectId));

        if (!managerProject.getManager().user().equals(manager)) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not manager of project " + projectId);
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

        if (!project.getManager().user().equals(manager)) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not manager of project " + project.getId());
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

        if (!project.getManager().user().equals(updater) && !project.getLead().user().equals(updater)) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not manager or lead of project " + project.getId());
        }

        return task;
    }

    public BugReport getBugReportForMembersUpdateIfHasAccess(String userId, String bugReportId) {
        var updater = userRepo.getUserById(userId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));

        var bugReport = bugReportRepo.getBugReportById(bugReportId).map((r) -> r)
                .orElseThrow(() -> new IllegalArgumentException("no such task " + bugReportId));

        var project = bugReport.getProject();

        if (!project.getManager().user().equals(updater) && !project.getLead().user().equals(updater)) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not manager or lead of project " + project.getId());
        }

        return bugReport;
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
                                "no such user " + updater + " in project "
                                        + project.getId()));

        if (updaterProjectMember.role() != ProjectRole.DEV && updaterProjectMember.role() != ProjectRole.LEAD) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not dev of project " + project.getId());
        }

        return task;
    }

    public BugReport getBugReportForStatusUpdateIfHasAccess(String userId, String bugReportId) {
        var updater = userRepo.getUserById(userId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));

        var bugReport = bugReportRepo.getBugReportById(bugReportId).map((t) -> t)
                .orElseThrow(() -> new IllegalArgumentException("no such bug report " + bugReportId));

        var project = bugReport.getProject();

        var updaterProjectMember = project.getMembers().stream()
                .filter((projectMember) -> projectMember.user().equals(updater)).findFirst()
                .map((projectMember) -> projectMember)
                .orElseThrow(
                        () -> new IllegalArgumentException(
                                "no such user " + updater + " in project "
                                        + project.getId()));

        if (updaterProjectMember.role() != ProjectRole.DEV
                && updaterProjectMember.role() != ProjectRole.TESTER) {
            throw new IllegalArgumentException(
                    "user " + userId + " is not dev or tester of project " + project.getId());
        }

        return bugReport;
    }
}
