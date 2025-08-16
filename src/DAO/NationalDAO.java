package DAO;

import MODEL.National;
import DB.DbConnection;

import java.sql.*;

public class NationalDAO {

    public void insertNational(National national) throws Exception {
        Connection conn = DbConnection.getConnection();
        String sql = "INSERT INTO National (NationalName) VALUES (?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, national.getNationalName());
        stmt.executeUpdate();
        System.out.println("✅ National added successfully.");
        conn.close();
    }

    public void deleteNational(int nationalId) throws Exception {
        Connection conn = DbConnection.getConnection();
        String sql = "DELETE FROM National WHERE NationalId = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, nationalId);
        stmt.executeUpdate();
        System.out.println("✅ National deleted successfully.");
        conn.close();
    }
}