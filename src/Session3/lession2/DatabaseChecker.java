package Session3.lession2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseChecker {
    public static void printStatus(int pId, String bId) {
        try (Connection conn = DB_Connection.openConnection()) {
            PreparedStatement ps1 = conn.prepareStatement("SELECT status FROM PATIENTS WHERE pId = ?");
            ps1.setInt(1, pId);
            ResultSet rs1 = ps1.executeQuery();
            if (rs1.next()) System.out.println("BN " + pId + ": " + rs1.getString("status"));

            PreparedStatement ps2 = conn.prepareStatement("SELECT status FROM BEDS WHERE bId = ?");
            ps2.setString(1, bId);
            ResultSet rs2 = ps2.executeQuery();
            if (rs2.next()) System.out.println("Giường " + bId + ": " + rs2.getString("status"));

            PreparedStatement ps3 = conn.prepareStatement("SELECT COUNT(*) FROM INVOICES WHERE pId = ?");
            ps3.setInt(1, pId);
            ResultSet rs3 = ps3.executeQuery();
            if (rs3.next()) System.out.println("Hóa đơn: " + rs3.getInt(1));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
