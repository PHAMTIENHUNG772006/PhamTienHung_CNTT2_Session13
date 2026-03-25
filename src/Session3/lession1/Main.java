package Session3.lession1;

import Session3.lession1.dao.DB_Connection;
import Session3.lession1.presentaticon.View;

public class Main {
    public static void main(String[] args) {
        /*
        1. Rủi ro & Bẫy lỗi (Edge Cases)
        Sai định dạng: Nhập chữ vào ô số tiền/tuổi (Gây Crash).
        Tranh chấp giường: Hai người cùng chọn 1 giường trống cùng lúc.
        Lỗi nửa chừng: Thu tiền xong nhưng mạng lag không kịp gán giường (Bệnh nhân mất tiền oan).

        2. Cấu trúc Database
        patient: id, name, age.
        Patient_Wallet: patient_id (FK), balance.
        Bed: bed_id, patient_id (FK), status ('EMPTY'/'OCCUPIED').

        3. Luồng xử lý (Transaction)
        Check: Kiểm tra giường có 'EMPTY' không.
        Start: conn.setAutoCommit(false).
        Execute: * INSERT patient -> Lấy id.
        INSERT Patient_Wallet (Lưu tiền).
        UPDATE Bed (Gán id, đổi status).
        End: commit() nếu xong hết, rollback() nếu có 1 lỗi nhỏ nhất.

         */
        DB_Connection.createTable();
        View view = new View();

        view.start();
    }
}
