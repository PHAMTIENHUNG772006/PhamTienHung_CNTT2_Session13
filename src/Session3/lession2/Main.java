package Session3.lession2;


public class Main {
    public static void main(String[] args) {
        DB_Connection.initDatabase();
        DischargeController controller = new DischargeController();

        System.out.println("--- Test Case 2 (Rollback) ---");
        controller.processDischarge(101, "G01", 500000, true);
        DatabaseChecker.printStatus(101, "G01");

        System.out.println("\n--- Test Case 1 (Thành công) ---");
        controller.processDischarge(101, "G01", 500000, false);
        DatabaseChecker.printStatus(101, "G01");
    }
}
