package Session1.lession1;


import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        /*
        Nếu không thực hiện setAutoCommit thì sau khi thực hiện các lệnh xong nó sẽ tự động commit vì bản chất
        nó luôn true trừ khi cập nhật lại bang false nếu có sảy ra lỗi trong quá trình biên dịnh thì nó sẽ tự động commit
        làm cho trừ số lượng mà không có đơn thuốc nào được tạo ra
         */

        DB_Connection.createTable();

        HospitalDao hospitalDao = new HospitalDao();


        hospitalDao.dispensingMedication(2,2);



    }
}
