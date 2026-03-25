package Session3.lession1.dao;


import java.sql.Connection;

public class BedDAO {

    public boolean isBedEmpty(Connection conn, int bedId) throws Exception {
        String sql = "SELECT status FROM bed WHERE bed_id = ?";
        var ps = conn.prepareStatement(sql);
        ps.setInt(1, bedId);
        var rs = ps.executeQuery();

        if (rs.next()) {
            return "EMPTY".equals(rs.getString("status"));
        }
        return false;
    }

    public void assignBed(Connection conn, int bedId, int patientId) throws Exception {
        String sql = "UPDATE bed SET patient_id=?, status='OCCUPIED' WHERE bed_id=?";
        var ps = conn.prepareStatement(sql);
        ps.setInt(1, patientId);
        ps.setInt(2, bedId);
        ps.executeUpdate();
    }
}