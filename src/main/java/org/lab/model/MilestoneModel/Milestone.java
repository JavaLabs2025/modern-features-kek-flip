package org.lab.model.MilestoneModel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import org.lab.model.ProjectModel.Project;
import org.lab.model.TaskModel.Task;

public class Milestone {
    private final String id;
    private final Project project;
    private String name;
    private LocalDate start;
    private LocalDate end;
    private MilestoneStatus status;

    private final List<Task> tasks;

    public Milestone(String id, Project project, String name, LocalDate start, LocalDate end) {
        this.id = Objects.requireNonNull(id);
        this.project = project;
        this.name = Objects.requireNonNull(name);
        this.start = Objects.requireNonNull(start);
        this.end = Objects.requireNonNull(end);
        status = MilestoneStatus.OPEN;
        tasks = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public Project getProject() {
        return project;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public LocalDate getStart() {
        return start;
    }

    public void setStart(LocalDate start) {
        this.start = Objects.requireNonNull(start);
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = Objects.requireNonNull(end);
    }

    public MilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(MilestoneStatus status) {
        this.status = Objects.requireNonNull(status);
    }

    public void addTask(Task task) {
        tasks.add(Objects.requireNonNull(task));
    }

    public List<Task> getTasks() {
        return Collections.unmodifiableList(tasks);
    }
}
