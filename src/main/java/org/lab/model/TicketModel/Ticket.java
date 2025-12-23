package org.lab.model.TicketModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.lab.model.ProjectModel.ProjectMember;

public abstract class Ticket<TStatus, TRole> {
    private String id;
    private String name;
    private String description;

    private final Map<TRole, List<ProjectMember>> members;

    private ProjectMember assignee;
    private TStatus status;

    public Ticket(String id, String name, String description, TStatus initialStatus) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.description = Objects.requireNonNull(description);
        members = new HashMap<>();
        status = Objects.requireNonNull(initialStatus);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = Objects.requireNonNull(description);
    }

    protected void addToTicker(TRole role, ProjectMember member) {
        members.putIfAbsent(role, new ArrayList<>());
        members.get(role).add(member);
    }

    public Map<TRole, List<ProjectMember>> getTicketMembers() {
        return Collections.unmodifiableMap(members);
    }

    public ProjectMember getAssignee() {
        return assignee;
    }

    public void assign(ProjectMember assignee) {
        this.assignee = assignee;
    }

    public TStatus getStatus() {
        return status;
    }

    public void setStatus(TStatus status) {
        this.status = Objects.requireNonNull(status);
    }
}
