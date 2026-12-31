package com.kodnest.placement;

import java.util.Scanner;

import com.kodnest.placement.dao.CandidateDAO;
import com.kodnest.placement.dao.DriveDAO;
import com.kodnest.placement.model.Candidate;
import com.kodnest.placement.model.Drive;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CandidateDAO candidateDAO = new CandidateDAO();
    private static final DriveDAO driveDAO = new DriveDAO();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== PLACEMENT DRIVE MANAGEMENT SYSTEM =====");
            System.out.println("1. Manage Candidates");
            System.out.println("2. Manage Company Drives");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1 ->
                        candidateMenu();
                    case 2 ->
                        driveMenu();
                    case 3 -> {
                        System.out.println("Exiting Application...");
                        scanner.close();
                        return;
                    }
                    default ->
                        System.out.println("Invalid Choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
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
            System.out.print("Enter Choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1 -> {
                        Candidate candidate = readCandidate(0);
                        int id = candidateDAO.insert(candidate);
                        System.out.println("Candidate Registered! ID: " + id);
                    }
                    case 2 ->
                        candidateDAO.findAll()
                                .forEach(System.out::println);

                    case 3 -> {
                        int id = readInt("Enter Candidate ID: ");
                        Candidate candidate = candidateDAO.findById(id);
                        System.out.println(candidate == null
                                ? "Candidate Not Found" : candidate);
                    }
                    case 4 -> {
                        int id = readInt("Enter Candidate ID to Update: ");
                        Candidate candidate = readCandidate(id);
                        System.out.println(candidateDAO.update(candidate)
                                ? "Candidate Updated Successfully"
                                : "Candidate Not Found");
                    }
                    case 5 -> {
                        int id = readInt("Enter Candidate ID to Delete: ");
                        System.out.println(candidateDAO.delete(id)
                                ? "Candidate Deleted Successfully"
                                : "Candidate Not Found");
                    }
                    case 6 -> {
                        return;
                    }
                    default ->
                        System.out.println("Invalid Choice.");
                }

            } catch (Exception e) {
                System.out.println("Operation Failed: " + e.getMessage());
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
            System.out.print("Enter Choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1 -> {
                        Drive drive = readDrive(0);
                        int id = driveDAO.insert(drive);
                        System.out.println("Drive Created! ID: " + id);
                    }
                    case 2 ->
                        driveDAO.findAll()
                                .forEach(System.out::println);

                    case 3 -> {
                        int id = readInt("Enter Drive ID: ");
                        Drive drive = driveDAO.findById(id);
                        System.out.println(drive == null
                                ? "Drive Not Found" : drive);
                    }
                    case 4 -> {
                        int id = readInt("Enter Drive ID to Update: ");
                        Drive drive = readDrive(id);
                        System.out.println(driveDAO.update(drive)
                                ? "Drive Updated Successfully"
                                : "Drive Not Found");
                    }
                    case 5 -> {
                        int id = readInt("Enter Drive ID to Delete: ");
                        System.out.println(driveDAO.delete(id)
                                ? "Drive Deleted Successfully"
                                : "Drive Not Found");
                    }
                    case 6 -> {
                        return;
                    }
                    default ->
                        System.out.println("Invalid Choice.");
                }

            } catch (Exception e) {
                System.out.println("Operation Failed: " + e.getMessage());
            }
        }
    }

    private static Candidate readCandidate(int id) {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Qualification: ");
        String qualification = scanner.nextLine();

        double cgpa = readDouble("Enter CGPA: ");
        int backlogs = readInt("Enter Backlogs: ");

        return new Candidate(id, name, email, qualification, cgpa, backlogs);
    }

    private static Drive readDrive(int id) {
        System.out.print("Enter Company Name: ");
        String companyName = scanner.nextLine();

        System.out.print("Enter Role: ");
        String role = scanner.nextLine();

        double minCgpa = readDouble("Enter Minimum CGPA: ");
        int maxBacklogs = readInt("Enter Maximum Backlogs: ");

        return new Drive(id, companyName, role, minCgpa, maxBacklogs);
    }

    private static int readInt(String message) {
        System.out.print(message);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private static double readDouble(String message) {
        System.out.print(message);
        return Double.parseDouble(scanner.nextLine().trim());
    }
}
