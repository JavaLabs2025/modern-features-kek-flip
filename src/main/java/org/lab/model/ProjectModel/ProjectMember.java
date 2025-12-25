package org.lab.model.ProjectModel;

import org.lab.model.UserModel.User;

public record ProjectMember(User user, ProjectRole role) {
}
