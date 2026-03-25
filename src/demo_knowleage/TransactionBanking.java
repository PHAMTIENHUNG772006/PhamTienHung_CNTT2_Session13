package demo_knowleage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionBanking {

    public static void sendMoney(){
        try (
                Connection connection = DB_Connection.openConnection();
                ){
            connection.setAutoCommit(false);


            PreparedStatement pre = connection.prepareCall("update Account set balance = balance - ? where account_id = ?");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
