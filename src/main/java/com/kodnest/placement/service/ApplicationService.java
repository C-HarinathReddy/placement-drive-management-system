package com.kodnest.placement.service;

import java.sql.SQLException;
import java.util.Locale;

import com.kodnest.placement.dao.ApplicationDAO;
import com.kodnest.placement.dao.CandidateDAO;
import com.kodnest.placement.dao.DriveDAO;
import com.kodnest.placement.model.Candidate;
import com.kodnest.placement.model.Drive;

public class ApplicationService {

    private final CandidateDAO candidateDao = new CandidateDAO();
    private final DriveDAO driveDao = new DriveDAO();
    private final ApplicationDAO applicationDao = new ApplicationDAO();
    private final EligibilityService eligibility = new EligibilityService();

    public String apply(int candidateId, int driveId)
            throws SQLException {

        Candidate candidate = candidateDao.findById(candidateId);

        if (candidate == null) {
            return "Candidate not found";
        }

        Drive drive = driveDao.findById(driveId);

        if (drive == null) {
            return "Drive not found";
        }

        String reason = eligibility.reasonIfIneligible(candidate, drive);

        if (reason != null) {
            return "NOT ELIGIBLE: " + reason;
        }

        if (applicationDao.alreadyApplied(candidateId, driveId)) {
            return "Candidate already applied to this drive";
        }

        int id = applicationDao.insert(candidateId, driveId);

        return "Application created with ID: " + id
                + " | Status: APPLIED";
    }

    public String changeStatus(int applicationId, String value)
            throws SQLException {

        String status = value.trim().toUpperCase(Locale.ROOT);

        if (!status.equals("APPLIED")
                && !status.equals("SHORTLISTED")
                && !status.equals("SELECTED")
                && !status.equals("REJECTED")) {

            return "Invalid status. Use APPLIED, SHORTLISTED, "
                    + "SELECTED or REJECTED";
        }

        return applicationDao.updateStatus(applicationId, status)
                ? "Application status updated"
                : "Application not found";
    }
}
