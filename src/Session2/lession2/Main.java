package Session2.lession2;

import Session2.lession1.DB_Connection;
import Session2.lession1.HospitalDao;
import Session2.lession2.dao.DashboardDAO;
import Session2.lession2.model.PatientService;
import Session2.lession2.model.Service;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {

        DB_Connection.createTable();

        DashboardDAO dao = new DashboardDAO();
        dao.getDashboard().forEach(System.out::println);
    }
}
