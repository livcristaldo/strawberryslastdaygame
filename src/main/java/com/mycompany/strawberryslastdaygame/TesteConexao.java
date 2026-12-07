package com.mycompany.strawberryslastdaygame;

import java.sql.Connection;
import java.sql.SQLException;

public class TesteConexao {

    public static void main(String[] args) throws SQLException {

        Connection conexao = Conexao.conectar();

        if (conexao != null) {
            System.out.println("Teste realizado com sucesso!");
        } else {
            System.out.println("Falha na conexão!");
        }
    }
}