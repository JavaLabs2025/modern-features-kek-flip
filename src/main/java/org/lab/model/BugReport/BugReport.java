package org.lab.model.BugReport;

import org.lab.model.TicketModel.Ticket;

public final class BugReport extends Ticket<BugReportStatus, BugReportRole> {

    public BugReport(String id, String name, String description) {
        super(id, name, description, BugReportStatus.OPEN);
    }

}
