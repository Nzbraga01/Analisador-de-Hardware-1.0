/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import Database.Conexoes;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author nb882
 */
public class UsuarioDAO {
    public boolean salvar(String email, String senha) {

        String sql
                = "INSERT INTO usuarios(email, senha) VALUES (?, ?)";

        try (
                Connection conn = Conexoes.conectar(); PreparedStatement stmt
                = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, senha);

            stmt.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}
