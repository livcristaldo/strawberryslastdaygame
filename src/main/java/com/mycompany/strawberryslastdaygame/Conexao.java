/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.strawberryslastdaygame;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author nunes
 */
public class Conexao {

    private static String url = "jdbc:postgresql://localhost:5432/StrawberrysLastDay";
    private static String usuario = "postgres";
    private static String senha = "livialinda";

    public static Connection conectar() throws SQLException {

        Connection connection =
                DriverManager.getConnection(url, usuario, senha);

        return connection;
    }
}