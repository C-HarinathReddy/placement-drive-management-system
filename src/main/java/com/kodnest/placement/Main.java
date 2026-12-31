package com.kodnest.placement;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.kodnest.placement.dao.ApplicationDAO;
import com.kodnest.placement.dao.CandidateDAO;
import com.kodnest.placement.dao.DriveDAO;
import com.kodnest.placement.dao.ReportDAO;
import com.kodnest.placement.model.Candidate;
import com.kodnest.placement.model.Drive;
import com.kodnest.placement.model.PlacementApplication;
import com.kodnest.placement.service.ApplicationService;
import com.kodnest.placement.service.EligibilityService;
import com.kodnest.placement.util.DBConnection;

public class Main {

    private static final Scanner input = new Scanner(System.in);

    private static final CandidateDAO candidateDao = new CandidateDAO();
    private static final DriveDAO driveDao = new DriveDAO();
    private static final ApplicationDAO applicationDao = new ApplicationDAO();
    private static final ReportDAO reportDao = new ReportDAO();

    private static final EligibilityService eligibility
            = new EligibilityService();

    private static final ApplicationService applications
            = new ApplicationService();

    public static void main(String[] args) {

        try (Connection ignored = DBConnection.getConnection()) {
            System.out.println("Database connection ready");
        } catch (SQLException e) {
            System.out.println("Cannot connect to MySQL: " + e.getMessage());
            System.out.println("Check MySQL, placement_db and credentials.");
            return;
        }

        while (true) {
            System.out.println("\n===== PLACEMENT DRIVE MANAGEMENT SYSTEM =====");
            System.out.println("1. Manage Candidates");
            System.out.println("2. Manage Company Drives");
            System.out.println("3. Check Candidate Eligibility");
            System.out.println("4. Manage Applications");
            System.out.println("5. View Placement Reports");
            System.out.println("6. Exit");

            try {
                switch (readInt("Enter your choice: ")) {

                    case 1 ->
                        candidateMenu();

                    case 2 ->
                        driveMenu();

                    case 3 -> {
                        int cid = readInt("Candidate ID: ");
                        int did = readInt("Drive ID: ");
                        System.out.println(eligibility.check(cid, did));
                    }

                    case 4 ->
                        applicationMenu();

                    case 5 ->
                        reportMenu();

                    case 6 -> {
                        System.out.println("Exiting Application...");
                        return;
                    }

                    default ->
                        System.out.println("Invalid choice");
                }

            } catch (SQLException | IllegalArgumentException e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }
    }

    private static void candidateMenu() {

        while (true) {
            System.out.println("\n===== CANDIDATE MANAGEMENT =====");
            System.out.println("1. Register Candidate");
            System.out.println("2. View All Candidates");
            System.out.println("3. Search Candidate by ID");
            System.out.println("4. Update Candidate");
            System.out.println("5. Delete Candidate");
            System.out.println("6. Back");

            try {
                switch (readInt("Enter Choice: ")) {

                    case 1 -> {
                        int id = candidateDao.insert(readCandidate(0));
                        System.out.println("Candidate Registered! ID: " + id);
                    }

                    case 2 ->
                        printRows(candidateDao.findAll());

                    case 3 -> {
                        Candidate c = candidateDao.findById(
                                readInt("Enter Candidate ID: "));
                        System.out.println(c == null ? "Candidate Not Found" : c);
                    }

                    case 4 -> {
                        int id = readInt("Enter Candidate ID to Update: ");

                        if (candidateDao.findById(id) == null) {
                            System.out.println("Candidate Not Found");
                        } else {
                            boolean updated = candidateDao.update(
                                    readCandidate(id));
                            System.out.println(updated
                                    ? "Candidate Updated Successfully"
                                    : "Candidate Not Found");
                        }
                    }

                    case 5 -> {
                        boolean deleted = candidateDao.delete(
                                readInt("Enter Candidate ID to Delete: "));
                        System.out.println(deleted
                                ? "Candidate Deleted Successfully"
                                : "Candidate Not Found");
                    }

                    case 6 -> {
                        return;
                    }

                    default ->
                        System.out.println("Invalid Choice");
                }

            } catch (SQLException | IllegalArgumentException e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }
    }

    private static void driveMenu() {

        while (true) {
            System.out.println("\n===== COMPANY DRIVE MANAGEMENT =====");
            System.out.println("1. Create Company Drive");
            System.out.println("2. View All Drives");
            System.out.println("3. Search Drive by ID");
            System.out.println("4. Update Drive");
            System.out.println("5. Delete Drive");
            System.out.println("6. Back");

            try {
                switch (readInt("Enter Choice: ")) {

                    case 1 -> {
                        int id = driveDao.insert(readDrive(0));
                        System.out.println("Drive Created! ID: " + id);
                    }

                    case 2 ->
                        printRows(driveDao.findAll());

                    case 3 -> {
                        Drive d = driveDao.findById(
                                readInt("Enter Drive ID: "));
                        System.out.println(d == null ? "Drive Not Found" : d);
                    }

                    case 4 -> {
                        int id = readInt("Enter Drive ID to Update: ");

                        if (driveDao.findById(id) == null) {
                            System.out.println("Drive Not Found");
                        } else {
                            boolean updated = driveDao.update(readDrive(id));
                            System.out.println(updated
                                    ? "Drive Updated Successfully"
                                    : "Drive Not Found");
                        }
                    }

                    case 5 -> {
                        boolean deleted = driveDao.delete(
                                readInt("Enter Drive ID to Delete: "));
                        System.out.println(deleted
                                ? "Drive Deleted Successfully"
                                : "Drive Not Found");
                    }

                    case 6 -> {
                        return;
                    }

                    default ->
                        System.out.println("Invalid Choice");
                }

            } catch (SQLException | IllegalArgumentException e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }
    }

    private static void applicationMenu() {

        while (true) {
            System.out.println("\n===== PLACEMENT APPLICATIONS =====");
            System.out.println("1. Apply for a Drive");
            System.out.println("2. View All Applications");
            System.out.println("3. View Applications for a Drive");
            System.out.println("4. Search Application by ID");
            System.out.println("5. Update Application Status");
            System.out.println("6. Back");

            try {
                switch (readInt("Enter Choice: ")) {

                    case 1 -> {
                        int cid = readInt("Candidate ID: ");
                        int did = readInt("Drive ID: ");
                        System.out.println(applications.apply(cid, did));
                    }

                    case 2 ->
                        printRows(applicationDao.findAll());

                    case 3 -> {
                        int did = readInt("Drive ID: ");
                        printRows(applicationDao.findByDrive(did));
                    }

                    case 4 -> {
                        PlacementApplication app
                                = applicationDao.findById(
                                        readInt("Application ID: "));

                        System.out.println(
                                app == null ? "Application Not Found" : app);
                    }

                    case 5 -> {
                        int id = readInt("Application ID: ");
                        String status = readText("New Status: ");

                        System.out.println(
                                applications.changeStatus(id, status));
                    }

                    case 6 -> {
                        return;
                    }

                    default ->
                        System.out.println("Invalid Choice");
                }

            } catch (SQLException | IllegalArgumentException e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }
    }

    private static void reportMenu() {

        while (true) {
            System.out.println("\n===== PLACEMENT REPORTS =====");
            System.out.println("1. Total Candidates");
            System.out.println("2. Total Drives");
            System.out.println("3. Total Applications");
            System.out.println("4. Candidates for a Drive");
            System.out.println("5. Selected Candidates for a Drive");
            System.out.println("6. Application Count per Drive");
            System.out.println("7. Back");

            try {
                switch (readInt("Enter Choice: ")) {

                    case 1 ->
                        System.out.println(
                                "Total Candidates: " + reportDao.countCandidates());

                    case 2 ->
                        System.out.println(
                                "Total Drives: " + reportDao.countDrives());

                    case 3 ->
                        System.out.println(
                                "Total Applications: " + reportDao.countApplications());

                    case 4 -> {
                        int id = readInt("Drive ID: ");
                        printRows(reportDao.candidatesForDrive(id, false));
                    }

                    case 5 -> {
                        int id = readInt("Drive ID: ");
                        printRows(reportDao.candidatesForDrive(id, true));
                    }

                    case 6 ->
                        printRows(reportDao.applicationsPerDrive());

                    case 7 -> {
                        return;
                    }

                    default ->
                        System.out.println("Invalid Choice");
                }

            } catch (SQLException | IllegalArgumentException e) {
                System.out.println("Operation failed: " + e.getMessage());
            }
        }
    }

    private static Candidate readCandidate(int id) {

        String name = readText("Name: ");
        String email = readText("Email: ");
        String qualification = readText("Qualification: ");
        double cgpa = readCgpa("CGPA (0-10): ");
        int backlogs = readNonNegativeInt("Active Backlogs: ");

        if (!email.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }

        return new Candidate(
                id, name, email, qualification, cgpa, backlogs);
    }

    private static Drive readDrive(int id) {

        String company = readText("Company Name: ");
        String role = readText("Job Role: ");
        double cgpa = readCgpa("Minimum CGPA (0-10): ");
        int backlogs = readNonNegativeInt("Maximum Backlogs: ");

        return new Drive(id, company, role, cgpa, backlogs);
    }

    private static String readText(String label) {

        System.out.print(label);
        String value = input.nextLine().trim();

        if (value.isBlank()) {
            throw new IllegalArgumentException("Value cannot be empty");
        }

        return value;
    }

    private static int readInt(String label) {
        return Integer.parseInt(readText(label));
    }

    private static int readNonNegativeInt(String label) {

        int value = readInt(label);

        if (value < 0) {
            throw new IllegalArgumentException("Value cannot be negative");
        }

        return value;
    }

    private static double readCgpa(String label) {

        double value = Double.parseDouble(readText(label));

        if (!Double.isFinite(value) || value < 0 || value > 10) {
            throw new IllegalArgumentException(
                    "CGPA must be between 0 and 10");
        }

        return value;
    }

    private static void printRows(List<?> rows) {

        if (rows.isEmpty()) {
            System.out.println("No Records Found");
            return;
        }

        for (Object row : rows) {
            System.out.println(row);
        }
    }
}
