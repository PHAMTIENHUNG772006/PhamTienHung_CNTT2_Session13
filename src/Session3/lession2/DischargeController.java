package Session3.lession2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DischargeController {
    public void processDischarge(int patientId, String bedId, double amount, boolean simulateError) {
        Connection conn = null;
        try {
            conn = DB_Connection.openConnection();
            conn.setAutoCommit(false);

            String sql1 = "INSERT INTO INVOICES (pId, amount) VALUES (?, ?)";
            PreparedStatement ps1 = conn.prepareStatement(sql1);
            ps1.setInt(1, patientId);
            ps1.setDouble(2, amount);
            ps1.executeUpdate();

            String sql2 = "UPDATE PATIENTS SET status = 'Đã xuất viện' WHERE pId = ?";
            PreparedStatement ps2 = conn.prepareStatement(sql2);
            ps2.setInt(1, patientId);
            ps2.executeUpdate();

            String tableName = simulateError ? "BEDS_ERROR" : "BEDS";
            String sql3 = "UPDATE " + tableName + " SET status = 'Trống', pId = NULL WHERE bId = ?";
            PreparedStatement ps3 = conn.prepareStatement(sql3);
            ps3.setString(1, bedId);
            ps3.executeUpdate();

            conn.commit();
            System.out.println("Thành công");
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
