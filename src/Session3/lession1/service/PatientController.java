package Session3.lession1.service;



import Session1.lession1.DB_Connection;
import Session3.lession1.dao.BedDAO;
import Session3.lession1.dao.PatientDAO;
import Session3.lession1.dao.WalletDAO;

import java.sql.Connection;

public class PatientController {

    private PatientDAO patientDAO = new PatientDAO();
    private BedDAO bedDAO = new BedDAO();
    private WalletDAO walletDAO = new WalletDAO();

    public void admitPatient(String name, int age, int bedId, double money) {
        Connection conn = null;
        try {
            conn = DB_Connection.openConnection();
            conn.setAutoCommit(false);

            if (!bedDAO.isBedEmpty(conn, bedId)) {
                throw new Exception("Giường này đã có bệnh nhân, vui lòng chọn giường khác!");
            }


            int patientId = patientDAO.insertPatient(conn, name, age);


            walletDAO.addMoney(conn, patientId, money);

            bedDAO.assignBed(conn, bedId, patientId);

            conn.commit();
            System.out.println("đăng kí thành công");

        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
            try {
                conn.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
