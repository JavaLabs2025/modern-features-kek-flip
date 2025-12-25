package org.lab.services;

import java.util.List;

import org.lab.dto.UserDTO;
import org.lab.model.BugReport.BugReport;
import org.lab.model.ProjectModel.Project;
import org.lab.model.TaskModel.Task;
import org.lab.repositories.BugReportRepo.BugReportRepo;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.TaskRepo.TaskRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class UserService {
    private final UserRepo userRepo;
    private final ProjectRepo projectRepo;
    private final TaskRepo ticketRepo;
    private final BugReportRepo bugReportRepo;

    public UserService(UserRepo userRepo, ProjectRepo projectRepo, TaskRepo taskRepo, BugReportRepo bugReportRepo) {
        this.userRepo = userRepo;
        this.projectRepo = projectRepo;
        this.ticketRepo = taskRepo;
        this.bugReportRepo = bugReportRepo;
    }

    public String registerUser(String name, String email) {
        if (name == "") {
            throw new IllegalArgumentException("user name cannot be empty");
        }

        if (email == "") {
            throw new IllegalArgumentException("user email cannot be empty");
        }

        var userDTO = new UserDTO(email, name);
        return userRepo.save(userDTO).id();
    }

    public List<Project> getUserProjects(String userId) {
        return userRepo.getUserById(userId)
                .map((user) -> projectRepo.getUserProjects(user))
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));
    }

    List<Task> getUserTasks(String userId) {
        return userRepo.getUserById(userId)
                .map((user) -> ticketRepo.getUserTasks(user))
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));
    }

    List<BugReport> getUserBugReports(String userId) {
        return userRepo.getUserById(userId)
                .map((user) -> bugReportRepo.getUserBugReports(user))
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));
    }
}
