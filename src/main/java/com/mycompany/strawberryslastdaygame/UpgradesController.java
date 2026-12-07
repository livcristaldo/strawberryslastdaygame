
package com.mycompany.strawberryslastdaygame;

import javafx.fxml.FXML;

public class UpgradesController {

    @FXML
    private void abrirLoja() {
        ManuseioCenas.abrirLoja();
    }

    @FXML
    private void abrirInventario() {
        ManuseioCenas.abrirInventario();
    }

    @FXML
    private void voltar() {
        ManuseioCenas.abrirGameplay();
    }
}
