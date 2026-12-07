
package com.mycompany.strawberryslastdaygame;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class InventarioController {

    @FXML
    private Label lblFragmentoAzul;

    @FXML
    private Label lblFragmentoAmarelo;

    @FXML
    private Label lblFragmentoVerde;

    @FXML
    private Label lblFragmentoRosa;

    @FXML
    private Label lblFragmentoRoxo;

    @FXML
    private Label lblTotal;

    @FXML
    public void initialize() {

        atualizarInventario();
    }

    private void atualizarInventario() {

        Jogador jogador = GameplayController.getJogador();

        lblFragmentoAzul.setText(
                "Azul - Empatia: " + jogador.getFragmentoAzul()
        );

        lblFragmentoAmarelo.setText(
                "Amarelo - Esperança: " + jogador.getFragmentoAmarelo()
        );

        lblFragmentoVerde.setText(
                "Verde - Equilíbrio: " + jogador.getFragmentoVerde()
        );

        lblFragmentoRosa.setText(
                "Rosa - Carinho: " + jogador.getFragmentoRosa()
        );

        lblFragmentoRoxo.setText(
                "Roxo - Criatividade: " + jogador.getFragmentoRoxo()
        );

        lblTotal.setText(
                "Total de fragmentos: " + jogador.calcularTotal()
        );
    }

    @FXML
    private void voltar() {

        ManuseioCenas.abrirGameplay();
    }
}
