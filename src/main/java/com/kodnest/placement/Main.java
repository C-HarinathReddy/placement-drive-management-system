package com.kodnest.placement;

import java.sql.SQLException;
import java.util.Scanner;

import com.kodnest.placement.dao.CandidateDAO;
import com.kodnest.placement.model.Candidate;

public class Main {

    public static void main(String[] args) {

        CandidateDAO dao = new CandidateDAO();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== CANDIDATE MANAGEMENT =====");
            System.out.println("1. Register Candidate");
            System.out.println("2. View All Candidates");
            System.out.println("3. Search Candidate by ID");
            System.out.println("4. Update Candidate");
            System.out.println("5. Delete Candidate");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {

                    case 1 -> {
                        Candidate candidate = readCandidate(scanner, 0);
                        int id = dao.insert(candidate);
                        System.out.println("Candidate Registered! ID: " + id);
                    }

                    case 2 -> {
                        var candidates = dao.findAll();

                        if (candidates.isEmpty()) {
                            System.out.println("No Candidates Found.");
                        } else {
                            candidates.forEach(System.out::println);
                        }
                    }

                    case 3 -> {
                        System.out.print("Enter Candidate ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        Candidate candidate = dao.findById(id);

                        System.out.println(
                                candidate == null ? "Candidate Not Found" : candidate
                        );
                    }

                    case 4 -> {
                        System.out.print("Enter Candidate ID to Update: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        Candidate candidate = readCandidate(scanner, id);

                        System.out.println(
                                dao.update(candidate)
                                ? "Candidate Updated Successfully"
                                : "Candidate Not Found"
                        );
                    }

                    case 5 -> {
                        System.out.print("Enter Candidate ID to Delete: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());

                        System.out.println(
                                dao.delete(id)
                                ? "Candidate Deleted Successfully"
                                : "Candidate Not Found"
                        );
                    }

                    case 6 -> {
                        System.out.println("Exiting Application...");
                        scanner.close();
                        return;
                    }

                    default ->
                        System.out.println("Invalid Choice.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }

    private static Candidate readCandidate(Scanner scanner, int id) {

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Qualification: ");
        String qualification = scanner.nextLine();

        System.out.print("Enter CGPA: ");
        double cgpa = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Enter Backlogs: ");
        int backlogs = Integer.parseInt(scanner.nextLine().trim());

        return new Candidate(
                id, name, email, qualification, cgpa, backlogs
        );
    }
}
