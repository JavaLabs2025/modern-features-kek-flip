package org.lab;

import java.time.LocalDate;
import java.util.stream.Collectors;

import org.lab.model.BugReport.BugReportRole;
import org.lab.model.BugReport.BugReportStatus;
import org.lab.model.MilestoneModel.MilestoneStatus;
import org.lab.model.ProjectModel.ProjectRole;
import org.lab.model.TaskModel.TaskRole;
import org.lab.model.TaskModel.TaskStatus;
import org.lab.repositories.BugReportRepo.InMemoryBugReportRepo;
import org.lab.repositories.MilestoneRepo.InMemoryMilestoneRepo;
import org.lab.repositories.ProjectRepo.InMemoryProjectRepo;
import org.lab.repositories.TaskRepo.InMemoryTaskRepo;
import org.lab.repositories.UserRepo.InMemoryUserRepo;
import org.lab.services.BugReportService;
import org.lab.services.MilestoneService;
import org.lab.services.ProjectService;
import org.lab.services.TaskService;
import org.lab.services.UserService;

public class Main {
    void main() {
        var userRepo = new InMemoryUserRepo();
        var projectRepo = new InMemoryProjectRepo();
        var milestoneRepo = new InMemoryMilestoneRepo();
        var taskRepo = new InMemoryTaskRepo();
        var bugReportRepo = new InMemoryBugReportRepo();

        var userService = new UserService(userRepo, projectRepo, taskRepo, bugReportRepo);
        var projectService = new ProjectService(userRepo, projectRepo, milestoneRepo, taskRepo, bugReportRepo);
        var milestoneService = new MilestoneService(userRepo, projectRepo, milestoneRepo, taskRepo, bugReportRepo);
        var taskService = new TaskService(userRepo, projectRepo, milestoneRepo, taskRepo, bugReportRepo);
        var bugReportService = new BugReportService(userRepo, projectRepo, milestoneRepo, taskRepo, bugReportRepo);

        var aliceManagerId = userService.registerUser("Alice Manager", "alice@example.com");
        var bobDevId = userService.registerUser("Bob Dev", "bob@example.com");
        var grokTesterId = userService.registerUser("Grok Tester", "grok@example.com");
        var zigLeadId = userService.registerUser("Zig Lead", "zig@example.com");

        var projectId = projectService.createProject("Project", aliceManagerId);
        projectService.updateLead(aliceManagerId, projectId, zigLeadId);
        projectService.addMember(aliceManagerId, projectId, bobDevId, ProjectRole.DEV);
        projectService.addMember(aliceManagerId, projectId, grokTesterId, ProjectRole.TESTER);

        projectRepo.getProjectById(projectId).ifPresent((project) -> {
            IO.println("Project " + project.getId() + " team");
            project.getMembers().stream().forEach((member) -> {
                IO.println(member.user().name() + " " + member.role().name());
            });
            IO.println();
        });

        var milestoneStart = LocalDate.of(2025, 10, 1);
        var milestoneEnd = LocalDate.of(2025, 11, 1);
        var milestoneId = milestoneService.createMilestone(aliceManagerId, projectId, "MVP Release", milestoneStart,
                milestoneEnd);

        milestoneRepo.getMilestoneById(milestoneId).ifPresent((milestone) -> {
            IO.println("Milestone " + milestoneId + " data");
            IO.println(milestone.getName() + " " + milestone.getStatus().name());
            IO.println();
        });
        milestoneService.updateMilestoneStatus(aliceManagerId, milestoneId, MilestoneStatus.ACTIVE);
        milestoneRepo.getMilestoneById(milestoneId).ifPresent((milestone) -> {
            IO.println("Milestone " + milestoneId + " data");
            IO.println(milestone.getName() + " " + milestone.getStatus().name());
            IO.println();
        });

        var taskId = taskService.createTask(aliceManagerId, milestoneId, "task", "task desc");
        taskRepo.getTaskById(taskId).ifPresent((task) -> {
            IO.println("Task " + taskId + " data");
            IO.println(task.getName() + " " + task.getDescription() + " " + task.getStatus().name());
            IO.println();
        });

        var taskStatus = taskService.getTaskStatus(taskId);
        IO.println("Task status " + taskStatus.name());
        IO.println();

        taskRepo.getTaskById(taskId).ifPresent((task) -> {
            IO.println("Task " + taskId + " members");
            task.getTicketMembers().entrySet().stream().forEach((memberEntry) -> {
                var membersString = memberEntry.getValue().stream().map((member) -> member.user().name())
                        .collect(Collectors.joining(", "));
                IO.print("Role " + memberEntry.getKey().name() + ": " + membersString);
            });
            IO.println();
        });
        taskService.addMemberToTask(zigLeadId, taskId, bobDevId, TaskRole.DEV);
        taskRepo.getTaskById(taskId).ifPresent((task) -> {
            IO.println("Task " + taskId + " members");
            task.getTicketMembers().entrySet().stream().forEach((memberEntry) -> {
                var membersString = memberEntry.getValue().stream().map((member) -> member.user().name())
                        .collect(Collectors.joining(", "));
                IO.print("Role " + memberEntry.getKey().name() + ": " + membersString);
            });
            IO.println();
        });

        taskService.updateTaskStatus(bobDevId, taskId, TaskStatus.IN_PROGESS);
        taskRepo.getTaskById(taskId).ifPresent((task) -> {
            IO.println("Task " + taskId + " data");
            IO.println(task.getName() + " " + task.getDescription() + " " + task.getStatus().name());
            IO.println();
        });

        var reportId = bugReportService.createBugReport(grokTesterId, projectId, "report", "report desc");
        bugReportRepo.getBugReportById(reportId).ifPresent((report) -> {
            IO.println("Report " + reportId + " data");
            IO.println(report.getName() + " " + report.getDescription() + " " + report.getStatus().name());
            IO.println();
        });

        var bugReportStatus = bugReportService.getBugReportStatus(reportId);
        IO.println("Report status " + bugReportStatus.name());
        IO.println();

        bugReportRepo.getBugReportById(reportId).ifPresent((report) -> {
            IO.println("Report " + reportId + " members");
            report.getTicketMembers().entrySet().stream().forEach((memberEntry) -> {
                var membersString = memberEntry.getValue().stream().map((member) -> member.user().name())
                        .collect(Collectors.joining(", "));
                IO.print("Role " + memberEntry.getKey().name() + ": " + membersString);
            });
            IO.println();
        });
        bugReportService.addMemberToBugReport(zigLeadId, reportId, bobDevId, BugReportRole.DEV);
        bugReportRepo.getBugReportById(reportId).ifPresent((task) -> {
            IO.println("Report " + reportId + " members");
            task.getTicketMembers().entrySet().stream().forEach((memberEntry) -> {
                var membersString = memberEntry.getValue().stream().map((member) -> member.user().name())
                        .collect(Collectors.joining(", "));
                IO.print("Role " + memberEntry.getKey().name() + ": " + membersString);
            });
            IO.println();
        });

        bugReportService.updateBugReportStatus(bobDevId, reportId, BugReportStatus.FIXED);
        bugReportRepo.getBugReportById(reportId).ifPresent((task) -> {
            IO.println("Report " + reportId + " data");
            IO.println(task.getName() + " " + task.getDescription() + " " + task.getStatus().name());
            IO.println();
        });
    }
}
