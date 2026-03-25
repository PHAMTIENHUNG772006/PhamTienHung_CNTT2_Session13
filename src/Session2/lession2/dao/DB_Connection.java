package Session2.lession2.dao;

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


        String createPatient = """
                CREATE TABLE IF NOT EXISTS patient (
                    patientId INT AUTO_INCREMENT PRIMARY KEY,
                    fullName VARCHAR(100) NOT NULL,
                    dob DATE,
                    gender VARCHAR(10),
                    phone VARCHAR(15),
                    email VARCHAR(100),
                    status VARCHAR(20) DEFAULT 'ACTIVE'
                ) ;
                """;

        String createMedicine = """
                CREATE TABLE IF NOT EXISTS medicine (
                    medicine_id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(100)
                );
                """;

        String createPrescription = """
                CREATE TABLE IF NOT EXISTS prescription (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    patientId INT,
                    medicine_id INT,
                    date DATE,
                    FOREIGN KEY (patientId) REFERENCES patient(patientId),
                    FOREIGN KEY (medicine_id) REFERENCES medicine(medicine_id)
                ) ;
                """;

        String createPatientWallet = """
                CREATE TABLE IF NOT EXISTS Patient_Wallet (
                    patient_id INT PRIMARY KEY,
                    balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
                ) ;
                """;

        String createBed = """
                CREATE TABLE IF NOT EXISTS Bed (
                    bed_id INT PRIMARY KEY AUTO_INCREMENT,
                    patient_id INT UNIQUE,
                    status VARCHAR(20) DEFAULT 'EMPTY',
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                    FOREIGN KEY (patient_id) REFERENCES Patient_Wallet(patient_id)
                ) ;
                """;


        String insertPatient = """
                INSERT INTO patient (fullName, dob, gender, phone, email, status) VALUES
                ('Nguyen Van A', '1990-05-15', 'Male', '0901234567', 'vana@gmail.com', 'ACTIVE'),
                ('Tran Thi B', '1985-10-20', 'Female', '0912345678', 'thib@gmail.com', 'IN_TREATMENT'),
                ('Le Van C', '2000-01-01', 'Male', '0923456789', 'vanc@gmail.com', 'DISCHARGED'),
                ('Pham Minh D', '1995-12-12', 'Male', '0934567890', 'minhd@gmail.com', 'ACTIVE'),
                ('Hoang Anh E', '1992-03-25', 'Female', '0945678901', 'anhe@gmail.com', 'IN_TREATMENT');
                """;

        String insertMedicine = """
                INSERT INTO medicine (name) VALUES
                ('Paracetamol'),
                ('Aspirin'),
                ('Vitamin C'),
                ('Amoxicillin'),
                ('Ibuprofen');
                """;

        String insertWallet = """
                INSERT INTO Patient_Wallet (patient_id, balance) VALUES
                (1, 500000),
                (2, 100000),
                (3, 200000),
                (4, 1000000),
                (5, 300000);
                """;

        String insertBed = """
                INSERT INTO Bed (patient_id, status) VALUES
                (1, 'OCCUPIED'),
                (2, 'OCCUPIED'),
                (3, 'OCCUPIED'),
                (NULL, 'EMPTY'),
                (NULL, 'EMPTY');
                """;

        try (Connection connection = openConnection()) {
            Statement stmt = connection.createStatement();

            stmt.executeUpdate("SET FOREIGN_KEY_CHECKS = 0");

            stmt.executeUpdate("DROP TABLE IF EXISTS prescription");
            stmt.executeUpdate("DROP TABLE IF EXISTS Bed");
            stmt.executeUpdate("DROP TABLE IF EXISTS Patient_Wallet");
            stmt.executeUpdate("DROP TABLE IF EXISTS medicine");
            stmt.executeUpdate("DROP TABLE IF EXISTS patient");
            stmt.executeUpdate("SET FOREIGN_KEY_CHECKS = 1");

            stmt.executeUpdate(createPatient);
            stmt.executeUpdate(createMedicine);
            stmt.executeUpdate(createPrescription);
            stmt.executeUpdate(createPatientWallet);
            stmt.executeUpdate(createBed);

            stmt.executeUpdate(insertPatient);
            stmt.executeUpdate(insertMedicine);
            stmt.executeUpdate(insertWallet);
            stmt.executeUpdate(insertBed);

            System.out.println("tạo bảng thành công");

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