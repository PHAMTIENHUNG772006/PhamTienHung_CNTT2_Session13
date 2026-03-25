package Session2.lession2.dao;

import Session2.lession2.model.PatientService;
import Session2.lession2.model.Service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class DashboardDAO {
    /*
    1. Phân tích Input / Output

Input:

Không có tham số
Dữ liệu từ: patient, prescription, medicine

Output:

List<PatientService>
Mỗi patient gồm: patientId, fullName, List<Service>
2. Đề xuất giải pháp
Giải pháp 1: N+1 Query
Query danh sách patient
Với mỗi patient → query tiếp medicine

Nhược điểm:

N+1 queries → chậm, tốn tài nguyên DB
Giải pháp 2: JOIN (Khuyến nghị)

Ý tưởng:
1 query duy nhất
Dùng Map để gộp dữ liệu trong Java
     */

    public List<PatientService> getDashboard() {
        List<PatientService> result = new ArrayList<>();
        Map<Integer, PatientService> map = new HashMap<>();

        String sql = """
            SELECT p.patientId, p.fullName,
                   m.medicine_id, m.name AS medicine_name
            FROM patient p
            LEFT JOIN prescription pr ON p.patientId = pr.patientId
            LEFT JOIN medicine m ON pr.medicine_id = m.medicine_id
        """;

        try (Connection conn = DB_Connection.openConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int patientId = rs.getInt("patientId");

                if (!map.containsKey(patientId)) {
                    PatientService patient = new PatientService(
                            patientId,
                            rs.getString("fullName")
                    );
                    map.put(patientId, patient);
                }

                int medicineId = rs.getInt("medicine_id");
                if (!rs.wasNull()) {
                    Service service = new Service(
                            medicineId,
                            rs.getString("medicine_name")
                    );
                    map.get(patientId).addService(service);
                }
            }

            result.addAll(map.values());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
}