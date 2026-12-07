
package com.mycompany.strawberryslastdaygame;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class JogadorDAO {

    public void salvar(Jogador jogador) {

        String sql = "INSERT INTO jogadores "
                + "(energia, moedas_prismaticas, fragmentos_prismaticos, "
                + "fragmento_azul, fragmento_amarelo, fragmento_verde, "
                + "fragmento_rosa, fragmento_roxo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection conexao = Conexao.conectar();

            if (conexao == null) {
                System.out.println("Não foi possível conectar ao banco!");
                return;
            }

            PreparedStatement comando = conexao.prepareStatement(
                    sql, PreparedStatement.RETURN_GENERATED_KEYS
            );

            comando.setInt(1, jogador.getEnergia());
            comando.setInt(2, jogador.getMoedasPrismaticas());
            comando.setInt(3, jogador.getFragmentosPrismaticos());

            comando.setBoolean(4, jogador.getFragmentoAzul());
            comando.setBoolean(5, jogador.getFragmentoAmarelo());
            comando.setBoolean(6, jogador.getFragmentoVerde());
            comando.setBoolean(7, jogador.getFragmentoRosa());
            comando.setBoolean(8, jogador.getFragmentoRoxo());

            comando.executeUpdate();

            ResultSet resultado = comando.getGeneratedKeys();

            if (resultado.next()) {
                jogador.setId(resultado.getInt(1));
            }

            System.out.println("Jogador salvo com sucesso!");

            resultado.close();
            comando.close();
            conexao.close();

        } catch (SQLException erro) {

            System.out.println("Erro ao salvar jogador: " + erro.getMessage());

        }
    }

    public Jogador buscar(int id) {

        String sql = "SELECT * FROM jogadores WHERE id = ?";

        try {

            Connection conexao = Conexao.conectar();

            if (conexao == null) {
                return null;
            }

            PreparedStatement comando = conexao.prepareStatement(sql);

            comando.setInt(1, id);

            ResultSet resultado = comando.executeQuery();

            if (resultado.next()) {

                Jogador jogador = new Jogador();

                jogador.setId(resultado.getInt("id"));
                jogador.setEnergia(resultado.getInt("energia"));
                jogador.setMoedasPrismaticas(
                        resultado.getInt("moedas_prismaticas")
                );
                jogador.setFragmentosPrismaticos(
                        resultado.getInt("fragmentos_prismaticos")
                );

                jogador.setFragmentoAzul(
                        resultado.getBoolean("fragmento_azul")
                );
                jogador.setFragmentoAmarelo(
                        resultado.getBoolean("fragmento_amarelo")
                );
                jogador.setFragmentoVerde(
                        resultado.getBoolean("fragmento_verde")
                );
                jogador.setFragmentoRosa(
                        resultado.getBoolean("fragmento_rosa")
                );
                jogador.setFragmentoRoxo(
                        resultado.getBoolean("fragmento_roxo")
                );

                resultado.close();
                comando.close();
                conexao.close();

                return jogador;
            }

            resultado.close();
            comando.close();
            conexao.close();

        } catch (SQLException erro) {

            System.out.println("Erro ao buscar jogador: " + erro.getMessage());

        }

        return null;
    }

    public void atualizar(int id, Jogador jogador) {

        String sql = "UPDATE jogadores SET energia = ?, "
                + "moedas_prismaticas = ?, fragmentos_prismaticos = ?, "
                + "fragmento_azul = ?, fragmento_amarelo = ?, "
                + "fragmento_verde = ?, fragmento_rosa = ?, "
                + "fragmento_roxo = ? WHERE id = ?";

        try {

            Connection conexao = Conexao.conectar();

            if (conexao == null) {
                System.out.println("Não foi possível conectar ao banco!");
                return;
            }

            PreparedStatement comando = conexao.prepareStatement(sql);

            comando.setInt(1, jogador.getEnergia());
            comando.setInt(2, jogador.getMoedasPrismaticas());
            comando.setInt(3, jogador.getFragmentosPrismaticos());

            comando.setBoolean(4, jogador.getFragmentoAzul());
            comando.setBoolean(5, jogador.getFragmentoAmarelo());
            comando.setBoolean(6, jogador.getFragmentoVerde());
            comando.setBoolean(7, jogador.getFragmentoRosa());
            comando.setBoolean(8, jogador.getFragmentoRoxo());

            comando.setInt(9, id);

            int linhas = comando.executeUpdate();

            if (linhas > 0) {
                System.out.println("Jogador atualizado com sucesso!");
            } else {
                System.out.println("Jogador não encontrado!");
            }

            comando.close();
            conexao.close();

        } catch (SQLException erro) {

            System.out.println("Erro ao atualizar jogador: " + erro.getMessage());

        }
    }
}
