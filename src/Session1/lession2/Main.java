package Session1.lession2;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        /*
       trong đây laaoj trình viên đã bỏ qua việc rollback khi sảy ra lỗi hoặc không thấy id , trong việc cập nhật thì ghi sai tên bảng invoices
        nó tạo ra exception sau khi câu lệnh truy vấn sai và tiền không bị trừ do đã tắt autocommit
       */

        DB_Connection.createTable();

        HospitalDao hospitalDao = new HospitalDao();

        hospitalDao.Payment_fees(4,16,2000);

    }
}
