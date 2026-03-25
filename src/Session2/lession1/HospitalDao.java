package Session2.lession1;

import Session1.lession1.DB_Connection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HospitalDao {

    public void DischargeAndPayment(int patientId, double amount) throws SQLException {
        Connection conn = null;
        try {
            conn = DB_Connection.openConnection();
            conn.setAutoCommit(false);

            String sqlCheckBalance = "select balance from Patient_Wallet where patient_id = ?";
            PreparedStatement pre1 = conn.prepareStatement(sqlCheckBalance);
            pre1.setInt(1, patientId);

            ResultSet rs = pre1.executeQuery();

            if (!rs.next()) {// tìm xem có trả về bản ghi nào không trả về bẫy 1
                throw new SQLException("Không tồn tại bệnh nhân");
            }

            double balance = rs.getDouble("balance");

            if (balance < amount){
                throw  new IllegalArgumentException("Số dư trong tài khoản không đủ để thành toán");
            }

            String deduct = "UPDATE Patient_Wallet SET balance = balance - ? WHERE patient_id = ?";
            PreparedStatement ps1 = conn.prepareStatement(deduct);
            ps1.setDouble(1, amount);
            ps1.setInt(2, patientId);
            int rs1 = ps1.executeUpdate();


            String updateBed = "UPDATE Bed SET status = 'EMPTY' WHERE patient_id = ?";
            PreparedStatement ps2 = conn.prepareStatement(updateBed);
            ps2.setInt(1, patientId);

            int rs2 = ps2.executeUpdate();

            String updatePatient = "UPDATE Patient SET status = 'DISCHARGED' WHERE patientId = ?";
            PreparedStatement ps3 = conn.prepareStatement(updatePatient);
            ps3.setInt(1, patientId);

            int rs3 = ps3.executeUpdate();

            if (rs1 == 0 || rs2 == 0 || rs3 == 0) {// trả về trong ba câu thực thi có đúng không bẫy 2
                throw new SQLException("Dữ liệu không hợp lệ");
            }


            conn.commit();
            System.out.println("Xuất viện và thanh toán thành công!");
        } catch (SQLException e) {
            System.out.println("Lỗi hệ thống: Không thể hoàn tất thanh toán. Chi tiết: " + e.getMessage());
         conn.rollback();
        }
    }
}
