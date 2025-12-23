package org.lab.repositories.MilestoneRepo;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.lab.dto.MilestoneDTO;
import org.lab.model.MilestoneModel.Milestone;

public class InMemoryMilestoneRepo implements MilestoneRepo {
    private final Map<UUID, Milestone> store = new HashMap<>();

    @Override
    public Milestone save(MilestoneDTO milestoneDTO) {
        var uuid = UUID.randomUUID();
        var milestone = new Milestone(uuid.toString(), milestoneDTO.project(), milestoneDTO.name(),
                milestoneDTO.start(), milestoneDTO.end());
        store.put(uuid, milestone);
        return milestone;
    }

    @Override
    public Optional<Milestone> getMilestoneById(String id) {
        var uuid = UUID.fromString(id);
        var milestone = Optional.ofNullable(store.get(uuid));
        return milestone;
    }

}
