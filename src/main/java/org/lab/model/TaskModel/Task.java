package org.lab.model.TaskModel;

import org.lab.model.TicketModel.Ticket;

public final class Task extends Ticket<TaskStatus, TaskRole> {

    public Task(String id, String name, String description) {
        super(id, name, description, TaskStatus.OPENED);
    }

}
