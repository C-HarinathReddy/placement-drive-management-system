package com.kodnest.placement;

import java.sql.Connection;
import java.sql.SQLException;

import com.kodnest.placement.util.DBConnection;

public class Main {

    public static void main(String[] args) {

        System.out.println("Placement Drive Management System");

        try (Connection connection
                = DBConnection.getConnection()) {

            System.out.println(
                    "Connected to placement_db successfully"
            );

        } catch (SQLException e) {

            System.out.println(
                    "Database connection failed: " + e.getMessage()
            );
        }
    }
}
