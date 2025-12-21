package org.lab.repositories.MilestoneRepo;

import org.lab.dto.MilestoneDTO;
import org.lab.model.MilestoneModel.Milestone;

public interface MilestoneRepo {
    Milestone save(MilestoneDTO milestoneDTO);
}
