package org.lab.dto;

import org.lab.model.ProjectModel.ProjectMember;

public record ProjectDTO(String name, ProjectMember manager) {
}