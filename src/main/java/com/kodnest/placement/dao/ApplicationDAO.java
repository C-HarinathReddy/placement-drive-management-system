package com.kodnest.placement.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.kodnest.placement.model.PlacementApplication;
import com.kodnest.placement.util.DBConnection;

public class ApplicationDAO {

    public boolean alreadyApplied(int candidateId, int driveId)
            throws SQLException {

        String sql = "SELECT 1 FROM applications "
                + "WHERE candidate_id=? AND drive_id=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, candidateId);
            ps.setInt(2, driveId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public int insert(int candidateId, int driveId)
            throws SQLException {

        String sql = "INSERT INTO applications "
                + "(candidate_id, drive_id, status, applied_date) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, candidateId);
            ps.setInt(2, driveId);
            ps.setString(3, "APPLIED");
            ps.setDate(4, Date.valueOf(LocalDate.now()));

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }

        throw new SQLException("Application ID was not generated");
    }

    public PlacementApplication findById(int id)
            throws SQLException {

        String sql = "SELECT * FROM applications WHERE application_id=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? readApplication(rs) : null;
            }
        }
    }

    public List<PlacementApplication> findAll()
            throws SQLException {

        List<PlacementApplication> result = new ArrayList<>();

        String sql = "SELECT * FROM applications ORDER BY application_id";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.add(readApplication(rs));
            }
        }

        return result;
    }

    public List<PlacementApplication> findByDrive(int driveId)
            throws SQLException {

        List<PlacementApplication> result = new ArrayList<>();

        String sql = "SELECT * FROM applications "
                + "WHERE drive_id=? ORDER BY application_id";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, driveId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(readApplication(rs));
                }
            }
        }

        return result;
    }

    public boolean updateStatus(int id, String status)
            throws SQLException {

        String sql = "UPDATE applications SET status=? "
                + "WHERE application_id=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    private PlacementApplication readApplication(ResultSet rs)
            throws SQLException {

        return new PlacementApplication(
                rs.getInt("application_id"),
                rs.getInt("candidate_id"),
                rs.getInt("drive_id"),
                rs.getString("status"),
                rs.getDate("applied_date").toLocalDate()
        );
    }
}
