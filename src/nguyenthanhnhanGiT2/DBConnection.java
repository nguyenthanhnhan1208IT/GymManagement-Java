

package nguyenthanhnhanGiT2;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/gym_management";

    private static final String USER = "root";

    private static final String PASSWORD = "Nhan211280@px123";

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("Ket noi MySQL thanh cong!");

            return conn;

        } catch (Exception e) {

            System.out.println("Ket noi that bai!");
            e.printStackTrace();

            return null;
        }
    }
}
