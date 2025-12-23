package org.lab.repositories.MilestoneRepo;

import java.util.Optional;

import org.lab.dto.MilestoneDTO;
import org.lab.model.MilestoneModel.Milestone;

public interface MilestoneRepo {
    Milestone save(MilestoneDTO milestoneDTO);

    Optional<Milestone> getMilestoneById(String id);
}
