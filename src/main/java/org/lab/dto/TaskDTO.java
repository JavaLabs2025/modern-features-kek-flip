package org.lab.dto;

import org.lab.model.MilestoneModel.Milestone;

public record TaskDTO(Milestone milestone, String name, String description) {
}
