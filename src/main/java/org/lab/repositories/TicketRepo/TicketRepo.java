package org.lab.repositories.TicketRepo;

import org.lab.dto.BugReportDTO;
import org.lab.dto.TaskDTO;
import org.lab.model.BugReport.BugReport;
import org.lab.model.TaskModel.Task;

public interface TicketRepo {
    Task saveTask(TaskDTO taskDTO);

    BugReport saveBugReport(BugReportDTO bugReportDTO);
}
