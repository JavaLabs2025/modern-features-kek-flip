package org.lab.model.BugReport;

import org.lab.model.ProjectModel.Project;
import org.lab.model.TicketModel.Ticket;

public final class BugReport extends Ticket<BugReportStatus, BugReportRole> {
    private final Project project;

    public BugReport(String id, Project project, String name, String description) {
        super(id, name, description, BugReportStatus.OPEN);

        this.project = project;
    }

    public Project getProject() {
        return project;
    }
}
