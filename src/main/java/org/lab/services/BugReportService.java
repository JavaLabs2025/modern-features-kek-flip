package org.lab.services;

import org.lab.dto.BugReportDTO;
import org.lab.model.BugReport.BugReportRole;
import org.lab.model.BugReport.BugReportStatus;
import org.lab.model.TaskModel.TaskStatus;
import org.lab.repositories.BugReportRepo.BugReportRepo;
import org.lab.repositories.MilestoneRepo.MilestoneRepo;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.TaskRepo.TaskRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class BugReportService {
    private final UserRepo userRepo;
    private final BugReportRepo bugReportRepo;

    private final AccessControl accessControl;

    public BugReportService(UserRepo userRepo, ProjectRepo projectRepo, MilestoneRepo milestoneRepo,
            TaskRepo taskRepo, BugReportRepo bugReportRepo) {
        this.userRepo = userRepo;
        this.bugReportRepo = bugReportRepo;

        this.accessControl = new AccessControl(userRepo, projectRepo, milestoneRepo, taskRepo, bugReportRepo);
    }

    public String createBugReport(String creatorId, String projectId, String name, String description) {
        var project = accessControl.getProjectForAddBugReportIfHasAccess(creatorId, projectId);
        var bugReportDTO = new BugReportDTO(project, name, description);
        var bugReport = bugReportRepo.save(bugReportDTO);
        project.attachBugReport(bugReport);
        return bugReport.getId();
    }

    public void addMemberToBugReport(String updaterId, String taskId, String memberId, BugReportRole role) {
        var testerUser = userRepo.getUserById(memberId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + memberId));

        var bugReport = accessControl.getBugReportForMembersUpdateIfHasAccess(updaterId, taskId);
        var project = bugReport.getProject();

        var projectMember = project.getMembers().stream()
                .filter((p) -> p.user().equals(testerUser)).findFirst()
                .map((p) -> p)
                .orElseThrow(
                        () -> new IllegalArgumentException(
                                "no such user " + memberId + " in project " + project.getId()));

        bugReport.addToTicker(role, projectMember);
    }

    public BugReportStatus getBugReportStatus(String bugReportId) {
        return bugReportRepo.getBugReportById(bugReportId)
                .map((task) -> task.getStatus())
                .orElseThrow(() -> new IllegalArgumentException("no such bug report " + bugReportId));
    }

    public void updateBugReportStatus(String updaterId, String taskId, TaskStatus status) {
        var task = accessControl.getTaskForStatusUpdateIfHasAccess(updaterId, taskId);
        task.setStatus(status);
    }
}
