package com.kodnest.placement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.kodnest.placement.model.Drive;
import com.kodnest.placement.util.DBConnection;

public class DriveDAO {

    public int insert(Drive d) throws SQLException {
        String sql = "INSERT INTO drives "
                + "(company_name, `role`, min_cgpa, max_backlogs) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, d.getCompanyName());
            ps.setString(2, d.getRole());
            ps.setDouble(3, d.getMinCgpa());
            ps.setInt(4, d.getMaxBacklogs());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }

        throw new SQLException("Drive ID was not generated");
    }

    public List<Drive> findAll() throws SQLException {
        List<Drive> drives = new ArrayList<>();
        String sql = "SELECT * FROM drives ORDER BY drive_id";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                drives.add(readDrive(rs));
            }
        }

        return drives;
    }

    public Drive findById(int id) throws SQLException {
        String sql = "SELECT * FROM drives WHERE drive_id=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? readDrive(rs) : null;
            }
        }
    }

    public boolean update(Drive d) throws SQLException {
        String sql = "UPDATE drives SET company_name=?, `role`=?, "
                + "min_cgpa=?, max_backlogs=? WHERE drive_id=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getCompanyName());
            ps.setString(2, d.getRole());
            ps.setDouble(3, d.getMinCgpa());
            ps.setInt(4, d.getMaxBacklogs());
            ps.setInt(5, d.getDriveId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM drives WHERE drive_id=?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Drive readDrive(ResultSet rs) throws SQLException {
        return new Drive(
                rs.getInt("drive_id"),
                rs.getString("company_name"),
                rs.getString("role"),
                rs.getDouble("min_cgpa"),
                rs.getInt("max_backlogs")
        );
    }
}
