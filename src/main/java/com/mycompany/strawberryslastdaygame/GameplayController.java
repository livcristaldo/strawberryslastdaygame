
package com.mycompany.strawberryslastdaygame;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class GameplayController {

    @FXML
    private VBox area;

    private static int vida = 100;
    private static int pontos = 0;

    private static int fase = 0;
    private static int vidaLagarta = 55;

    private static int dano = 25;

    private static String ultimaCor = "";

    private static Jogador jogador = new Jogador();

    private Label lblStatus;
    private Label lblMensagem;

    private String[] locais = {
        "Boutique da Cachinho de Framboesa",
        "Livraria da Amorinha",
        "Estúdio da Ameixinha",
        "Salão da Gotinha de Limão",
        "Mercado da Laranjinha",
        "Cafeteria da Moranguinho"
    };

    private String[] coresAbsorvidas = {
        "Rosa",
        "Azul",
        "Roxo",
        "Verde",
        "Amarelo",
        "Rosa"
    };

    @FXML
    public void initialize() {

        montarBatalha();
    }

    private void montarBatalha() {

        area.getChildren().clear();
        area.setAlignment(Pos.CENTER);
        area.setSpacing(15);

        Label titulo = new Label("Batalha Prismática");
        titulo.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        Label local = new Label(locais[fase]);
        local.setStyle("-fx-font-size: 20px;");

        lblStatus = new Label();

        atualizarStatus();

        lblMensagem = new Label(
                "Escolha uma cor para atacar a lagarta."
        );

        lblMensagem.setWrapText(true);

        Label inimigo = new Label(
                "A lagarta está absorvendo a cor: "
                + coresAbsorvidas[fase]
        );

        inimigo.setStyle("-fx-font-size: 16px;");

        HBox ataques = new HBox(10);
        ataques.setAlignment(Pos.CENTER);

        Button btnAzul = criarBotao("Azul - Empatia");
        Button btnAmarelo = criarBotao("Amarelo - Esperança");
        Button btnVerde = criarBotao("Verde - Equilíbrio");
        Button btnRosa = criarBotao("Rosa - Carinho");
        Button btnRoxo = criarBotao("Roxo - Criatividade");

        btnAzul.setOnAction(e -> atacar("Azul"));
        btnAmarelo.setOnAction(e -> atacar("Amarelo"));
        btnVerde.setOnAction(e -> atacar("Verde"));
        btnRosa.setOnAction(e -> atacar("Rosa"));
        btnRoxo.setOnAction(e -> atacar("Roxo"));

        ataques.getChildren().addAll(
                btnAzul,
                btnAmarelo,
                btnVerde,
                btnRosa,
                btnRoxo
        );

        area.getChildren().addAll(
                titulo,
                local,
                inimigo,
                lblStatus,
                lblMensagem,
                ataques
        );
    }

    private Button criarBotao(String texto) {

        Button botao = new Button(texto);

        botao.setStyle(
                "-fx-font-size: 14px;"
                + "-fx-padding: 10px;"
        );

        return botao;
    }

    private void atacar(String cor) {

        ultimaCor = cor;

        String corAbsorvida = coresAbsorvidas[fase];

        if (cor.equals(corAbsorvida)) {

            vidaLagarta = vidaLagarta + 15;

            if (vidaLagarta > 100) {
                vidaLagarta = 100;
            }

            vida = vida - 30;

            lblMensagem.setText(
                    "A lagarta absorveu sua cor e ficou mais forte!"
            );

        } else {

            vidaLagarta = vidaLagarta - dano;
            pontos = pontos + 10;

            lblMensagem.setText(
                    "O ataque prismático causou dano na lagarta!"
            );
        }

        if (vidaLagarta <= 0) {

            purificarLagarta();
            return;
        }

        if (vida <= 0) {

            vida = 100;
            vidaLagarta = 55;

            mostrarAlerta(
                    "Derrota",
                    "Moranguinho perdeu a batalha. Tente novamente!"
            );
        }

        atualizarStatus();
    }

    private void purificarLagarta() {

        jogador.setMoedasPrismaticas(
        jogador.getMoedasPrismaticas() + 20
        );

        fase++;

        adicionarFragmento();

        mostrarAlerta(
                "Lagarta purificada!",
                "Você recebeu 20 Moedas Prismáticas "
                + "e um Fragmento Prismático!"
        );

        mostrarRecompensa();
    }

    private void adicionarFragmento() {

        if (fase == 1 && !jogador.getFragmentoAzul()) {

            jogador.setFragmentoAzul(true);

        } else if (fase == 2 && !jogador.getFragmentoAmarelo()) {

            jogador.setFragmentoAmarelo(true);

        } else if (fase == 3 && !jogador.getFragmentoVerde()) {

            jogador.setFragmentoVerde(true);

        } else if (fase == 4 && !jogador.getFragmentoRosa()) {

            jogador.setFragmentoRosa(true);

        } else if (fase == 5 && !jogador.getFragmentoRoxo()) {

            jogador.setFragmentoRoxo(true);

        } else {
            return;
        }

        jogador.setFragmentosPrismaticos(
                jogador.getFragmentosPrismaticos() + 1
        );
    }

    private void mostrarRecompensa() {

        area.getChildren().clear();

        Label titulo = new Label("Área purificada!");
        titulo.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        Label mensagem = new Label(
                "A personagem foi salva e as cores voltaram ao local!"
        );

        Label recompensa = new Label(
                "Você recebeu 20 Moedas Prismáticas "
                + "e um Fragmento Prismático."
        );

        Button btnLoja = criarBotao("Ir para a Loja");

        btnLoja.setOnAction(e -> abrirCena("loja"));

        area.getChildren().addAll(
                titulo,
                mensagem,
                recompensa,
                btnLoja
        );
    }

    private void atualizarStatus() {

        lblStatus.setText(
                "Vida: " + vida
                + "     Vida da lagarta: " + vidaLagarta
                + "     Moedas: " + jogador.getMoedasPrismaticas()
                + "     Pontos: " + pontos
        );
    }

    private void mostrarAlerta(String titulo, String mensagem) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);

        alerta.showAndWait();
    }

    private void abrirCena(String nome) {

        try {

            App.setRoot(nome);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public static int getVida() {
        return vida;
    }

    public static int getMoedas() {
        return jogador.getMoedasPrismaticas();
    }

    public static int getPontos() {
        return pontos;
    }

    public static int getFase() {
        return fase;
    }

    public static Jogador getJogador() {
        return jogador;
    }

    public static void proximaBatalha() {

        if (fase >= 6) {

            try {
                App.setRoot("boss");

            } catch (IOException e) {
                e.printStackTrace();
            }

        } else {

            vidaLagarta = 55 + (fase * 10);

            try {
                App.setRoot("gameplay");

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
