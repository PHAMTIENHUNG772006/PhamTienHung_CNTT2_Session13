package Session2.lession1;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        /*
       trong đây laaoj trình viên đã bỏ qua việc rollback khi sảy ra lỗi hoặc không thấy id , trong việc cập nhật thì ghi sai tên bảng invoices
        nó tạo ra exception sau khi câu lệnh truy vấn sai và tiền không bị trừ do đã tắt autocommit
        Input / Output

Input:

patientId (INT): mã bệnh nhân
amount (DOUBLE): số tiền thanh toán

Output:

Thành công: “Xuất viện và thanh toán thành công”
Thất bại: “Lỗi hệ thống: …” (không tồn tại, không đủ tiền, lỗi SQL)
2. Giải pháp
Sử dụng Transaction (Connection) để đảm bảo toàn vẹn dữ liệu
Dùng try-catch:
Nếu lỗi → rollback()
Nếu thành công → commit()

Nguyên tắc: All or Nothing

3. Các bước xử lý
Mở kết nối
setAutoCommit(false)
Kiểm tra số dư
Nếu không đủ → báo lỗi
Update Bed → EMPTY
Update Patient → DISCHARGED
Kiểm tra kết quả update
Nếu lỗi → rollback()
Nếu thành công → commit()
Đóng kết nối
       */
        DB_Connection.createTable();

        HospitalDao hospitalDao = new HospitalDao();

//        hospitalDao.DischargeAndPayment(2,300);

        //tạo bẫy 1
//        hospitalDao.DischargeAndPayment(2,300000000);

        // tạo bẫy 2
        hospitalDao.DischargeAndPayment(10, 300000000);

    }
}
