package org.lab.services;

import java.time.LocalDate;

import org.lab.dto.MilestoneDTO;
import org.lab.model.MilestoneModel.MilestoneStatus;
import org.lab.repositories.BugReportRepo.BugReportRepo;
import org.lab.repositories.MilestoneRepo.MilestoneRepo;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.TaskRepo.TaskRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class MilestoneService {
    private final MilestoneRepo milestoneRepo;

    private final AccessControl accessControl;

    public MilestoneService(UserRepo userRepo, ProjectRepo projectRepo, MilestoneRepo milestoneRepo,
            TaskRepo taskRepo,  BugReportRepo bugReportRepo) {
        this.milestoneRepo = milestoneRepo;

        this.accessControl = new AccessControl(userRepo, projectRepo, milestoneRepo, taskRepo, bugReportRepo);
    }

    public String createMilestone(String managerId, String projectId, String name, LocalDate start, LocalDate end) {
        var project = accessControl.getProjectForCreateMilestoneIfHasAccess(managerId, projectId);
        var milestoneDTO = new MilestoneDTO(project, name, start, end);
        var milestone = milestoneRepo.save(milestoneDTO);
        project.addMilestone(milestone);
        return milestone.getId();
    }

    public void updateMilestoneStatus(String managerId, String milestoneId, MilestoneStatus status) {
        var milestone = accessControl.getMilestoneIfHasAccess(managerId, milestoneId);
        milestone.setStatus(status);
    }
}
