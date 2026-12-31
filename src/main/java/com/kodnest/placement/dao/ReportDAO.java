package com.kodnest.placement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.kodnest.placement.util.DBConnection;

public class ReportDAO {

    public int countCandidates() throws SQLException {
        return count("SELECT COUNT(*) FROM candidates");
    }

    public int countDrives() throws SQLException {
        return count("SELECT COUNT(*) FROM drives");
    }

    public int countApplications() throws SQLException {
        return count("SELECT COUNT(*) FROM applications");
    }

    private int count(String sql) throws SQLException {

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }

    public List<String> candidatesForDrive(
            int driveId, boolean selectedOnly) throws SQLException {

        String sql = "SELECT c.candidate_id, c.name, c.email, a.status "
                + "FROM applications a "
                + "JOIN candidates c ON c.candidate_id=a.candidate_id "
                + "WHERE a.drive_id=? "
                + (selectedOnly ? "AND a.status='SELECTED' " : "")
                + "ORDER BY c.candidate_id";

        List<String> result = new ArrayList<>();

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, driveId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(
                            rs.getInt("candidate_id") + " | "
                            + rs.getString("name") + " | "
                            + rs.getString("email") + " | "
                            + rs.getString("status")
                    );
                }
            }
        }

        return result;
    }

    public List<String> applicationsPerDrive()
            throws SQLException {

        String sql = "SELECT d.drive_id, d.company_name, d.`role`, "
                + "COUNT(a.application_id) AS total "
                + "FROM drives d LEFT JOIN applications a "
                + "ON a.drive_id=d.drive_id "
                + "GROUP BY d.drive_id, d.company_name, d.`role` "
                + "ORDER BY d.drive_id";

        List<String> result = new ArrayList<>();

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.add(
                        rs.getInt("drive_id") + " | "
                        + rs.getString("company_name") + " | "
                        + rs.getString("role") + " | Applications: "
                        + rs.getInt("total")
                );
            }
        }

        return result;
    }
}
