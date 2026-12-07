
package com.mycompany.strawberryslastdaygame;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MenuView {

    public VBox criarMenu() {

        VBox menu = new VBox(20);

        menu.setAlignment(Pos.CENTER);

        Label lblTitulo = new Label("Strawberry's Last Day");

        lblTitulo.setStyle(
                "-fx-font-size: 30px;"
                + "-fx-font-weight: bold;"
        );

        Button btnJogar = new Button("Jogar");
        Button btnRanking = new Button("Ranking");
        Button btnCreditos = new Button("Créditos");
        Button btnSair = new Button("Sair");

        MenuController controller = new MenuController();

        btnJogar.setOnAction(e -> controller.vaiJogar());
        btnRanking.setOnAction(e -> controller.vaiRanking());
        btnCreditos.setOnAction(e -> controller.vaiCreditos());
        btnSair.setOnAction(e -> controller.sair());

        menu.getChildren().addAll(
                lblTitulo,
                btnJogar,
                btnRanking,
                btnCreditos,
                btnSair
        );

        return menu;
    }
}
