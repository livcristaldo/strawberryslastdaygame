
package com.mycompany.strawberryslastdaygame;

import javafx.application.Platform;
import javafx.fxml.FXML;

public class MenuController {

    @FXML
    public void vaiJogar() {

        ManuseioCenas.abrirGameplay();
    }

    @FXML
    public void vaiRanking() {

        ManuseioCenas.abrirRanking();
    }

    @FXML
    public void vaiCreditos() {

        ManuseioCenas.abrirCreditos();
    }

    @FXML
    public void sair() {

        Platform.exit();
    }
}
