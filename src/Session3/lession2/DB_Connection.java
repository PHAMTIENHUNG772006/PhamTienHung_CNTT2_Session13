package Session3.lession2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DB_Connection {
    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/session1?createDatabaseIfNotExist=true";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "admin123";

    public static void initDatabase() {
        try (Connection conn = openConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute("SET FOREIGN_KEY_CHECKS = 0");
            stmt.execute("DROP TABLE IF EXISTS INVOICES, BEDS, PATIENTS");
            stmt.execute("SET FOREIGN_KEY_CHECKS = 1");

            stmt.execute("CREATE TABLE PATIENTS (pId INT PRIMARY KEY, name VARCHAR(50), status VARCHAR(20))");
            stmt.execute("CREATE TABLE BEDS (bId VARCHAR(10) PRIMARY KEY, pId INT, status VARCHAR(20))");
            stmt.execute("CREATE TABLE INVOICES (invId INT AUTO_INCREMENT PRIMARY KEY, pId INT, amount DOUBLE)");

            stmt.execute("INSERT INTO PATIENTS VALUES (101, 'Nguyễn Văn A', 'Đang điều trị')");
            stmt.execute("INSERT INTO BEDS VALUES ('G01', 101, 'Đang sử dụng')");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection openConnection() {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}