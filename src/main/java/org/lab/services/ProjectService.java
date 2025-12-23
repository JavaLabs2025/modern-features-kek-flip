package org.lab.services;

import org.lab.dto.ProjectDTO;
import org.lab.model.ProjectModel.ProjectMember;
import org.lab.model.ProjectModel.ProjectRole;
import org.lab.repositories.BugReportRepo.BugReportRepo;
import org.lab.repositories.MilestoneRepo.MilestoneRepo;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.TaskRepo.TaskRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class ProjectService {
    private final UserRepo userRepo;
    private final ProjectRepo projectRepo;

    private final AccessControl accessControl;

    public ProjectService(UserRepo userRepo, ProjectRepo projectRepo, MilestoneRepo milestoneRepo, TaskRepo taskRepo,
            BugReportRepo bugReportRepo) {
        this.userRepo = userRepo;
        this.projectRepo = projectRepo;

        this.accessControl = new AccessControl(userRepo, projectRepo, milestoneRepo, taskRepo, bugReportRepo);
    }

    public String createProject(String name, String managerUserId) {
        return userRepo.getUserById(managerUserId)
                .map((user) -> {
                    var projectManager = new ProjectMember(user, ProjectRole.MANAGER);
                    var projectDTO = new ProjectDTO(name, projectManager);
                    return projectRepo.save(projectDTO).getId();
                })
                .orElseThrow(() -> new IllegalArgumentException("no such user " + managerUserId));
    }

    public void updateLead(String managerId, String projectId, String leadId) {
        var project = accessControl.getProjectForUpdateLeadIfHasAccess(managerId, projectId);
        var leadUser = userRepo.getUserById(leadId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + leadId));

        var projectLead = new ProjectMember(leadUser, ProjectRole.LEAD);
        project.addMember(projectLead);
        project.setLead(projectLead);
    }

    public void addMember(String managerId, String projectId, String memberId, ProjectRole role) {
        var project = accessControl.getProjectForAddMemberIfHasAccess(managerId, projectId);
        var memberUser = userRepo.getUserById(memberId)
                .map((user) -> user)
                .orElseThrow(() -> new IllegalArgumentException("no such user " + memberId));

        var projectLead = new ProjectMember(memberUser, role);
        project.addMember(projectLead);
    }
}
