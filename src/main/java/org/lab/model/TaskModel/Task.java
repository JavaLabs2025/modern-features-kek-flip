package org.lab.model.TaskModel;

import org.lab.model.MilestoneModel.Milestone;
import org.lab.model.ProjectModel.ProjectMember;
import org.lab.model.TicketModel.Ticket;

public final class Task extends Ticket<TaskStatus, TaskRole> {
    private final Milestone milestone;

    public Task(String id, Milestone milestone, String name, String description) {
        super(id, name, description, TaskStatus.OPENED);

        this.milestone = milestone;
    }

    public Milestone getMilestone() {
        return milestone;
    }

    public void addDev(ProjectMember dev) {
        addToTicker(TaskRole.DEV, dev);
    }

    public void addTester(ProjectMember tester) {
        addToTicker(TaskRole.TESTER, tester);
    }
}
