package Session1.lession1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HospitalDao {

    public void dispensingMedication(int medicineId, int patientId) throws SQLException {
        Connection conn = null;
        try {
            conn = DB_Connection.openConnection();
            conn.setAutoCommit(false);


            String sqlUpdateInventory = "UPDATE medicine SET quantity = quantity - 1 WHERE medicine_id = ?";
            PreparedStatement ps1 = conn.prepareStatement(sqlUpdateInventory);
            ps1.setInt(1, medicineId);
            int rs1 =  ps1.executeUpdate();

            String sqlInsertHistory = "INSERT INTO prescription (patientId, medicine_id, date) VALUES (?, ?, now())";
            PreparedStatement ps2 = conn.prepareStatement(sqlInsertHistory);
            ps2.setInt(1, patientId);
            ps2.setInt(2, medicineId);
            int rs2 = ps2.executeUpdate();


            if (rs1 <= 0 || rs2 <= 0) {
                conn.rollback();
            } else {
                System.out.println("Cấp phát thuốc thành công!");
                conn.commit();
            }

        } catch (Exception e) {
            System.out.println("Có lỗi xảy ra: " + e.getMessage());
            conn.rollback();
        } finally {
            conn.close();
        }
    }
}
