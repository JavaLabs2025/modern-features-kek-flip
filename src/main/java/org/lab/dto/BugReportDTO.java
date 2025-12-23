package org.lab.dto;

import org.lab.model.ProjectModel.Project;

public record BugReportDTO(Project project, String name, String description) {
}
