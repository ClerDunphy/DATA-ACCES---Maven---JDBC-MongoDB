package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Connection parameters
public class ConnectionExc {

    private static final String URL ="jdbc:mysql://127.0.0.1:3306/excursionsdata?serverTimezone=UTC";
    private static final String USER ="root";
    private static final String PASS ="cococuca";

    public static Connection get() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
