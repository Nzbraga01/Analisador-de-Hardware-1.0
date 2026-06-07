/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author nb882
 */
public class Conexoes {

    private static final String URL =
            "jdbc:mysql://localhost:3306/analisador_hardware";

    private static final String USER = "root";

    private static final String PASSWORD = "Nb8825290@#";

    public static Connection conectar() throws SQLException {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }

}