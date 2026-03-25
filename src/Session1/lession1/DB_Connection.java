package Session1.lession1;

import java.sql.*;

public class DB_Connection {
    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/session1?createDatabaseIfNotExist=true";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "admin123";

    public static void createTable() {

        String createPatient = """
                   String createPatient = ""\"
                         CREATE TABLE IF NOT EXISTS patient (
                             patientId INT AUTO_INCREMENT PRIMARY KEY,
                             fullName VARCHAR(100) NOT NULL,
                             dob DATE,
                             gender VARCHAR(10),
                             phone VARCHAR(15),
                             email VARCHAR(100),
                             status VARCHAR(20) DEFAULT 'ACTIVE' 
                         )
                     ""\";
                """;

        String createMedicine = """
                    CREATE TABLE IF NOT EXISTS medicine (
                        medicine_id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(100) NOT NULL,
                        description VARCHAR(255),
                        price DECIMAL(10,2),
                        quantity INT
                    )
                """;

        String createPrecription = """
                    CREATE TABLE IF NOT EXISTS prescription (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        patientId INT,
                        medicine_id INT,
                        date DATE,
                        FOREIGN KEY (patientId) REFERENCES patient(patientId),
                        FOREIGN KEY (medicine_id) REFERENCES medicine(medicine_id)
                    )
                """;

        try (Connection connection = openConnection()) {
            Statement stmt = connection.createStatement();
            stmt.executeUpdate(createPatient);
            stmt.executeUpdate(createMedicine);
            stmt.executeUpdate(createPrecription);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static java.sql.Connection openConnection() {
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
