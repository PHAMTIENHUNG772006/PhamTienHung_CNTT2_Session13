package Session1.lession2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DB_Connection {
    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/session1?createDatabaseIfNotExist=true";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "admin123";

    public static void createTable() {

        String createPatient_wallet = """
                   CREATE TABLE IF NOT EXISTS Patient_Wallet (
                         patient_id INT PRIMARY KEY,
                         balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
                         updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
                     );
                """;

        String createInvoices = """
                   CREATE TABLE IF NOT EXISTS Invoices (
               invoice_id INT PRIMARY KEY AUTO_INCREMENT,
                 patient_id INT,
                 amount DECIMAL(15, 2) NOT NULL,
               status VARCHAR(20) DEFAULT 'PENDING', 
                   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
               FOREIGN KEY (patient_id) REFERENCES Patient_Wallet(patient_id)
               );
                """;



        try (Connection connection = openConnection()) {
            Statement stmt = connection.createStatement();
            stmt.executeUpdate(createPatient_wallet);
            stmt.executeUpdate(createInvoices);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static Connection openConnection() {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("không biết");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Lỗi SQL : kêết nối thất bại");
            e.printStackTrace();
        }
        return null;
    }
}
