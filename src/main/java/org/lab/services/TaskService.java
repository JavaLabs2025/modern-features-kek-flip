package org.lab.services;

import org.lab.dto.TaskDTO;
import org.lab.model.TaskModel.TaskRole;
import org.lab.model.TaskModel.TaskStatus;
import org.lab.repositories.BugReportRepo.BugReportRepo;
import org.lab.repositories.MilestoneRepo.MilestoneRepo;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.TaskRepo.TaskRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class TaskService {
    private final UserRepo userRepo;
    private final TaskRepo taskRepo;

    private final AccessControl accessControl;

    public TaskService(UserRepo userRepo, ProjectRepo projectRepo, MilestoneRepo milestoneRepo,
            TaskRepo taskRepo, BugReportRepo bugReportRepo) {
        this.userRepo = userRepo;
        this.taskRepo = taskRepo;

        this.accessControl = new AccessControl(userRepo, projectRepo, milestoneRepo, taskRepo, bugReportRepo);
    }

    public String createTask(String creatorId, String milestoneId, String name, String description) {
        var milestone = accessControl.getMilestoneIfHasAccess(creatorId, milestoneId);
        var taskDTO = new TaskDTO(milestone, name, description);
        var task = taskRepo.save(taskDTO);
        milestone.addTask(task);
        return task.getId();
    }

    public void addMemberToTask(String updaterId, String taskId, String memberId, TaskRole role) {
        var devUser = userRepo.getUserById(memberId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + memberId));

        var task = accessControl.getTaskForMembersUpdateIfHasAccess(updaterId, taskId);
        var project = task.getMilestone().getProject();

        var projectMember = project.getMembers().stream()
                .filter((p) -> p.user().equals(devUser)).findFirst()
                .map((p) -> p)
                .orElseThrow(
                        () -> new IllegalArgumentException(
                                "no such user " + memberId + " in project " + project.getId()));

        task.addToTicker(role, projectMember);
    }

    public TaskStatus getTaskStatus(String taskId) {
        return taskRepo.getTaskById(taskId)
                .map((task) -> task.getStatus())
                .orElseThrow(() -> new IllegalArgumentException("no such task " + taskId));
    }

    public void updateTaskStatus(String updaterId, String taskId, TaskStatus status) {
        var task = accessControl.getTaskForStatusUpdateIfHasAccess(updaterId, taskId);
        task.setStatus(status);
    }
}
