package org.lab.repositories.TicketRepo;

import java.util.List;

import org.lab.dto.BugReportDTO;
import org.lab.dto.TaskDTO;
import org.lab.model.BugReport.BugReport;
import org.lab.model.TaskModel.Task;
import org.lab.model.UserModel.User;

public interface TicketRepo {
    Task saveTask(TaskDTO taskDTO);

    BugReport saveBugReport(BugReportDTO bugReportDTO);

    List<Task> getUserTasks(User user);

    List<BugReport> getUserBugReports(User user);
}
