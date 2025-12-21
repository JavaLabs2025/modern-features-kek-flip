package org.lab.services;

import java.util.List;

import org.lab.dto.UserDTO;
import org.lab.model.BugReport.BugReport;
import org.lab.model.ProjectModel.Project;
import org.lab.model.TaskModel.Task;
import org.lab.model.UserModel.User;
import org.lab.repositories.ProjectRepo.ProjectRepo;
import org.lab.repositories.TicketRepo.TicketRepo;
import org.lab.repositories.UserRepo.UserRepo;

public class UserService {
    private final UserRepo userRepo;
    private final ProjectRepo projectRepo;
    private final TicketRepo ticketRepo;

    public UserService(UserRepo userRepo, ProjectRepo projectRepo, TicketRepo ticketRepo) {
        this.userRepo = userRepo;
        this.projectRepo = projectRepo;
        this.ticketRepo = ticketRepo;
    }

    public User registerUser(String name, String email) {
        if (name == "") {
            throw new IllegalArgumentException("user name cannot be empty");
        }

        if (email == "") {
            throw new IllegalArgumentException("user email cannot be empty");
        }

        var userDTO = new UserDTO(email, name);
        return userRepo.save(userDTO);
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
                .map((user) -> ticketRepo.getUserBugReports(user))
                .orElseThrow(() -> new IllegalArgumentException("no such user " + userId));
    }
}
