package org.lab.model.ProjectModel;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import org.lab.model.BugReport.BugReport;
import org.lab.model.MilestoneModel.Milestone;

public class Project {
    private String id;
    private String name;
    private ProjectMember lead;
    private ProjectMember manager;
    private final Set<ProjectMember> members;

    private Milestone activeMilestone;
    private final Set<Milestone> milestones;

    private final Set<BugReport> bugReports;

    public Project(String id, String name, ProjectMember manager) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.manager = Objects.requireNonNull(manager);

        members = new HashSet<>();
        members.add(manager);

        milestones = new HashSet<>();
        bugReports = new HashSet<>();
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

    public ProjectMember getLead() {
        return lead;
    }

    public void setLead(ProjectMember lead) {
        if (!members.contains(lead)) {
            throw new IllegalArgumentException("user must be in project");
        }

        if (lead.role() != ProjectRole.LEAD) {
            throw new IllegalArgumentException("project member must be lead");
        }

        this.lead = lead;
    }

    public ProjectMember getManager() {
        return manager;
    }

    public void setManager(ProjectMember manager) {
        if (!members.contains(manager)) {
            throw new IllegalArgumentException("user must be in project");
        }

        if (manager.role() != ProjectRole.MANAGER) {
            throw new IllegalArgumentException("project member must be manager");
        }

        this.manager = Objects.requireNonNull(manager);
    }

    public void addMember(ProjectMember member) {
        members.add(member);
    }

    public Set<ProjectMember> getMembers() {
        return members;
    }

    public Milestone getActiveMilestone() {
        return activeMilestone;
    }

    public void setActiveMilestone(Milestone activeMilestone) {
        if (!milestones.contains(activeMilestone)) {
            throw new IllegalArgumentException("milestones must be in project");
        }

        this.activeMilestone = activeMilestone;
    }

    public void addMilestone(Milestone milestone) {
        if (!milestone.getProject().getId().equals(id)) {
            String message = new StringBuilder()
                    .append("cannot add ").append(milestone.getId()).append(" to project ").append(id).append((". "))
                    .append(milestone.getId()).append(" already in project ").append(milestone.getProject().getId())
                    .toString();

            throw new IllegalArgumentException(message);
        }

        milestones.add(milestone);
    }

    public Set<Milestone> getMilestones() {
        return milestones;
    }

    public void attachBugReport(BugReport report) {
        bugReports.add(report);
    }

    public Set<BugReport> getBugReports() {
        return bugReports;
    }
}
