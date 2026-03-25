package Session1.lession2;

import Session1.lession1.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HospitalDao {

    public void Payment_fees(int patientId, int invoiceId, double amount) throws SQLException {
        Connection conn = null;
        try {
            conn = DB_Connection.openConnection();
            conn.setAutoCommit(false);

            String sqlDeductWallet = "UPDATE Patient_Wallet SET balance = balance - ? WHERE patient_id = ?";
            PreparedStatement ps1 = conn.prepareStatement(sqlDeductWallet);
            ps1.setDouble(1, amount);
            ps1.setInt(2, patientId);
            int rs1 = ps1.executeUpdate();


            String sqlUpdateInvoice = "UPDATE Invoices SET status = 'PAID' WHERE invoice_id = ?";
            PreparedStatement ps2 = conn.prepareStatement(sqlUpdateInvoice);
            ps2.setInt(1, invoiceId);
            int rs2 =  ps2.executeUpdate();


            if (rs1 <= 0 || rs2 <= 0) {
                conn.rollback();
            } else {
                System.out.println("Thanh toán hoàn tất!");
                conn.commit();
            }
        } catch (SQLException e) {
            System.out.println("Lỗi hệ thống: Không thể hoàn tất thanh toán. Chi tiết: " + e.getMessage());
         conn.rollback();
        }
    }
}
