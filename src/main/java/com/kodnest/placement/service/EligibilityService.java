package com.kodnest.placement.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.kodnest.placement.dao.CandidateDAO;
import com.kodnest.placement.dao.DriveDAO;
import com.kodnest.placement.model.Candidate;
import com.kodnest.placement.model.Drive;

public class EligibilityService {

    private final CandidateDAO candidateDao = new CandidateDAO();
    private final DriveDAO driveDao = new DriveDAO();

    public String check(int candidateId, int driveId)
            throws SQLException {

        Candidate candidate = candidateDao.findById(candidateId);
        if (candidate == null) {
            return "Candidate not found";
        }

        Drive drive = driveDao.findById(driveId);
        if (drive == null) {
            return "Drive not found";
        }

        String reason = reasonIfIneligible(candidate, drive);

        return reason == null
                ? "ELIGIBLE"
                : "NOT ELIGIBLE: " + reason;
    }

    public String reasonIfIneligible(Candidate candidate, Drive drive) {
        List<String> reasons = new ArrayList<>();

        if (candidate.getCgpa() < drive.getMinCgpa()) {
            reasons.add("CGPA below " + drive.getMinCgpa());
        }

        if (candidate.getBacklogs() > drive.getMaxBacklogs()) {
            reasons.add("Backlogs exceed " + drive.getMaxBacklogs());
        }

        return reasons.isEmpty()
                ? null
                : String.join("; ", reasons);
    }
}
