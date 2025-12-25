package org.lab.repositories.BugReportRepo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.lab.dto.BugReportDTO;
import org.lab.model.BugReport.BugReport;
import org.lab.model.UserModel.User;

public class InMemoryBugReportRepo implements BugReportRepo {
    private final Map<UUID, BugReport> store = new HashMap<>();

    @Override
    public BugReport save(BugReportDTO bugReportDTO) {
        var uuid = UUID.randomUUID();
        var bugReport = new BugReport(uuid.toString(), bugReportDTO.project(), bugReportDTO.name(),
                bugReportDTO.description());
        store.put(uuid, bugReport);
        return bugReport;
    }

    @Override
    public List<BugReport> getUserBugReports(User user) {
        return store.values().stream().filter((bugReport) -> bugReport.getAssignee().equals(user)).toList();
    }

    @Override
    public Optional<BugReport> getBugReportById(String id) {
        var uuid = UUID.fromString(id);
        var bugReport = Optional.ofNullable(store.get(uuid));
        return bugReport;
    }

}
