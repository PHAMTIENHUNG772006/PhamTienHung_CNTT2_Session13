package Session3.lession1.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class WalletDAO {

    public void addMoney(Connection conn, int patientId, double amount) throws Exception {
        String sql = "INSERT INTO patient_wallet(patient_id, balance) VALUES(?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, patientId);
        ps.setDouble(2, amount);
        ps.executeUpdate();
    }
}