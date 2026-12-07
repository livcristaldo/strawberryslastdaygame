
package com.mycompany.strawberryslastdaygame;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class RankingController {

    @FXML
    private Label lblRanking;

    @FXML
    public void initialize() {

        int pontos = GameplayController.getPontos();

        lblRanking.setText(
                "Sua pontuação: " + pontos + " pontos"
        );
    }

    @FXML
    private void voltar() {
        ManuseioCenas.abrirMenu();
    }
}
