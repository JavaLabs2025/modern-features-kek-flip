package org.lab.services;

import java.time.LocalDate;

import org.lab.dto.MilestoneDTO;
import org.lab.model.MilestoneModel.Milestone;
import org.lab.model.MilestoneModel.MilestoneStatus;
import org.lab.repositories.MilestoneRepo.MilestoneRepo;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class MilestoneService {
    private final MilestoneRepo milestoneRepo;

    private final AccessControl accessControl;

    public MilestoneService(UserRepo userRepo, ProjectRepo projectRepo, MilestoneRepo milestoneRepo) {
        this.milestoneRepo = milestoneRepo;

        this.accessControl = new AccessControl(userRepo, projectRepo, milestoneRepo);
    }

    public Milestone createMilestone(String managerId, String projectId, String name, LocalDate start, LocalDate end) {
        var project = accessControl.getProjectIfManager(managerId, projectId);
        var milestoneDTO = new MilestoneDTO(project, name, start, end);
        var milestone = milestoneRepo.save(milestoneDTO);
        project.addMilestone(milestone);
        return milestone;
    }

    public Milestone updateMilestoneStatus(String managerId, String milestoneId, MilestoneStatus status) {
        var milestone = accessControl.getMilestoneIfManager(managerId, milestoneId);
        milestone.setStatus(status);
        return milestone;
    }
}
