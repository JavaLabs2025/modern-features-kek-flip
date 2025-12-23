package org.lab.dto;

import java.time.LocalDate;

import org.lab.model.ProjectModel.Project;

public record MilestoneDTO(Project project, String name, LocalDate start, LocalDate end) {
}