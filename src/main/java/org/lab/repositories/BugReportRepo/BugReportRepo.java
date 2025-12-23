package org.lab.repositories.BugReportRepo;

import java.util.List;
import java.util.Optional;

import org.lab.dto.BugReportDTO;
import org.lab.model.BugReport.BugReport;
import org.lab.model.UserModel.User;

public interface BugReportRepo {
    BugReport saveBugReport(BugReportDTO bugReportDTO);

    List<BugReport> getUserBugReports(User user);

    Optional<BugReport> getBugReportById(String id);
}