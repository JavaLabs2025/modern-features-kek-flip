package org.lab.repositories.TicketRepo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.lab.dto.BugReportDTO;
import org.lab.dto.TaskDTO;
import org.lab.model.BugReport.BugReport;
import org.lab.model.TaskModel.Task;
import org.lab.model.UserModel.User;

public class InMemoryTicketRepo implements TicketRepo {
    private final Map<UUID, Task> taskStore = new HashMap<>();
    private final Map<UUID, BugReport> bugReportStore = new HashMap<>();

    @Override
    public Task saveTask(TaskDTO taskDTO) {
        var uuid = UUID.randomUUID();
        var task = new Task(uuid.toString(), taskDTO.name(), taskDTO.description());
        taskStore.put(uuid, task);
        return task;
    }

    @Override
    public BugReport saveBugReport(BugReportDTO bugReportDTO) {
        var uuid = UUID.randomUUID();
        var bugReport = new BugReport(uuid.toString(), bugReportDTO.name(), bugReportDTO.description());
        bugReportStore.put(uuid, bugReport);
        return bugReport;
    }

    @Override
    public List<Task> getUserTasks(User user) {
        return taskStore.values().stream().filter((task) -> task.getAssignee().equals(user)).toList();
    }

    @Override
    public List<BugReport> getUserBugReports(User user) {
        return bugReportStore.values().stream().filter((task) -> task.getAssignee().equals(user)).toList();
    }

}
