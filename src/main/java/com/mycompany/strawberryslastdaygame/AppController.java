
package com.mycompany.strawberryslastdaygame;

//import java.util.*;
import javafx.animation.*;
import javafx.application.Platform;
import javafx.geometry.*;
//import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class AppController {

    @javafx.fxml.FXML
    private VBox area;

    private static int moedas = 50;
    private static int pontos = 0;
    private static int vida = 100;
    private static int fase = 0;

    private static int inimigoVida = 55;

    private static final String[] locais = {
        "Boutique da Cachinho de Framboesa",
        "Livraria da Amorinha",
        "Estúdio da Ameixinha",
        "Salão da Gotinha de Limão",
        "Mercado da Laranjinha",
        "Cafeteria da Moranguinho"
    };

    private static final String[] fundos = {
        "boutique.png",
        "biblioteca.png",
        "atelie.png",
        "spa.png",
        "mercado.png",
        "cafeteria.png"
    };

    private static final String[] inimigos = {
        "lagarta.png",
        "lagarta_espelho.png",
        "lagarta_mutante.png",
        "lagarta.png",
        "lagarta_espelho.png",
        "lagarta_mutante.png"
    };

    private static final String[] intro = {
        "Em um lugar distante, existia uma vila onde todas as frutas viviam em perfeita harmonia.",
        "A vila tutti-frutti era conhecida por sua alegria, beleza e energia.",
        "Tudo começou quando Moranguinho percebeu que algo estava errado com sua amiga Cachinho de Framboesa.",
        "O tempo foi passando e cada vez mais as frutinhas ficavam desanimadas.",
        "Até chegar ao ponto de todas estarem sem energia, cansadas e tristes.",
        "Moranguinho percebeu a mudança drástica",
        "Então a Vila Tutti-Frutti também perdeu sua cor e alegria, junto às frutas.",
        "Moranguinho rapidamente foi a Boutique de Cachinho de Framboesa.",
        "Quando entrou lá, se deparou com uma cena assustadora…",
        "",
        "Decidida a salvar sua amiga, Moranguinho se prepara para a Luta.",
        "Sua vez!"
    };

    private static final String[] introImg = {
        "intro01.png",
        "intro02.png",
        "intro03.png",
        "intro04.png",
        "intro05.png",
        "intro06.png",
        "intro07.png",
        "intro08.png",
        "intro09.png",
        "intro10.png",
        "intro11.png",
        "intro12.png"
    };

    private static final String[] fim = {
        "Depois de tanta escuridão, a felicidade finalmente voltou a florescer em Vila Tutti-Frutti.",
        "Juntas novamente, as amigas descobriram que a amizade era sua maior força.",
        "Até mesmo aqueles que um dia espalharam a escuridão encontraram uma chance de recomeçar.",
        "E assim, todos viveram em paz, provando que sempre existe esperança para um novo começo."
    };

    private int indiceTexto = 0;
    private Timeline digitacao;


    public void initialize() {
        montar(App.getTelaAtual());
    }


    
    private void montar(String tela) {

    area.getChildren().clear();

    area.setSpacing(14);
    area.setAlignment(Pos.CENTER);
    area.setPadding(new Insets(22));

    area.setStyle(
            "-fx-background-color: linear-gradient(to bottom, #fff0f6, #f7d7e6);"
    );

    if (tela.equals("menu")) {
        menu();

    } else if (tela.equals("introducao")) {
        introducao(0);

    } else if (tela.equals("mapa")) {
        mapa();

    } else if (tela.equals("gameplay")) {
        batalha();

    } else if (tela.equals("recompensa")) {
        recompensa();

    } else if (tela.equals("loja")) {
        loja();

    } else if (tela.equals("upgrades")) {
        upgrades();

    } else if (tela.equals("inventario")) {
        inventario();

    } else if (tela.equals("boss")) {
        boss();

    } else if (tela.equals("final")) {
        finalizacao(0);

    } else if (tela.equals("ranking")) {
        ranking();

    } else {
        creditos();
    }
   
   }



    private void titulo(String texto) {

        Label lblTitulo = new Label(texto);

        lblTitulo.setFont(Font.font("Georgia", 27));
        lblTitulo.setTextFill(Color.web("#9b315d"));

        area.getChildren().add(lblTitulo);
    }


    private Button botao(String texto, Runnable acao) {

        Button btn = new Button(texto);

        btn.setStyle(
                "-fx-background-color: #c94f83; "
                + "-fx-text-fill: white; "
                + "-fx-font-size: 15px; "
                + "-fx-background-radius: 12; "
                + "-fx-padding: 10 24;"
        );

        btn.setOnAction(e -> acao.run());

        return btn;
    }


    private void imagem(String nome, double largura) {

        try {

            ImageView img = new ImageView(
                    new Image(getClass().getResourceAsStream("assets/" + nome))
            );

            img.setPreserveRatio(true);
            img.setFitWidth(largura);
            img.setFitHeight(360);

            area.getChildren().add(img);

        } catch (Exception e) {
        }
    }


    private void textoDigitado(String texto, Label label, Runnable fimAcao) {

        if (digitacao != null) {
            digitacao.stop();
        }

        label.setText("");

        final int[] i = {0};

        digitacao = new Timeline(
                new KeyFrame(Duration.millis(32), e -> {

                    if (i[0] < texto.length()) {

                        label.setText(
                                label.getText() + texto.charAt(i[0]++)
                        );

                    } else {

                        digitacao.stop();

                        if (fimAcao != null) {
                            fimAcao.run();
                        }
                    }
                })
        );

        digitacao.setCycleCount(Timeline.INDEFINITE);
        digitacao.play();
    }


    // TELA DO MENU

    private void menu() {

        imagem("menu.png", 850);

        titulo("Strawberry's Last Day");

        area.getChildren().addAll(
                botao("JOGAR", () -> ManuseioCenas.abrirIntroducao()),
                botao("RANKING", () -> ManuseioCenas.abrirRanking()),
                botao("CRÉDITOS", () -> ManuseioCenas.abrirCreditos()),
                botao("SAIR", () -> Platform.exit())
        );
    }


    // TELA DE INTRODUÇÃO

    private void introducao(int n) {

        area.getChildren().clear();

        if (n >= intro.length) {
            ManuseioCenas.abrirMapa();
            return;
        }

        imagem(introImg[n], 850);

        Label lblTexto = new Label();

        lblTexto.setWrapText(true);
        lblTexto.setMaxWidth(820);
        lblTexto.setFont(Font.font(20));
        lblTexto.setTextFill(Color.web("#66334b"));

        area.getChildren().add(lblTexto);

        textoDigitado(intro[n], lblTexto, () -> {});

        area.getChildren().add(
                botao(
                        n == intro.length - 1 ? "Ir para o mapa" : "Continuar",
                        () -> introducao(n + 1)
                )
        );
    }


    // TELA DO MAPA

    private void mapa() {

        titulo("Vila Tutti-Frutti");

        imagem("mapa_inicial.png", 900);

        area.getChildren().add(
                botao("Ir para a primeira área", () -> {

                    fase = 0;
                    inimigoVida = 55;

                    ManuseioCenas.abrirGameplay();
                })
        );

        area.getChildren().add(
                botao("Inventário", () -> ManuseioCenas.abrirInventario())
        );
    }


    // TELA DE BATALHA

    private void batalha() {

        titulo(locais[fase]);

        imagem(fundos[fase], 850);

        HBox personagens = new HBox(25);
        personagens.setAlignment(Pos.CENTER);

        try {

            ImageView moranguinho = new ImageView(
                    new Image(getClass().getResourceAsStream("assets/moranguinho.png"))
            );

            moranguinho.setFitWidth(170);
            moranguinho.setPreserveRatio(true);

            ImageView inimigo = new ImageView(
                    new Image(getClass().getResourceAsStream("assets/" + inimigos[fase]))
            );

            inimigo.setFitWidth(170);
            inimigo.setPreserveRatio(true);

            personagens.getChildren().addAll(moranguinho, inimigo);

        } catch (Exception ex) {
        }

        area.getChildren().add(personagens);

        Label lblStatus = new Label(
                "Sua vida: " + vida
                + "     Vida da lagarta: " + inimigoVida
                + "     Moedas: " + moedas
        );

        area.getChildren().add(lblStatus);

        area.getChildren().add(
                new Label("Escolha um cristal para lançar. A cor absorvida fortalece a lagarta.")
        );

        HBox ataques = new HBox(10);
        ataques.setAlignment(Pos.CENTER);

        for (String cor : new String[]{
            "Empatia (azul)",
            "Esperança (amarelo)",
            "Equilíbrio (verde)",
            "Afeto (rosa)",
            "Criatividade (roxo)"
        }) {

            ataques.getChildren().add(
                    botao(cor, () -> atacar(cor, lblStatus))
            );
        }

        area.getChildren().add(ataques);

        area.getChildren().add(
                botao("Abrir inventário", () -> ManuseioCenas.abrirInventario())
        );
    }


    private void atacar(String cor, Label status) {

        boolean certo = !(fase == 0 && cor.contains("rosa"))
                && !(fase == 1 && cor.contains("azul"))
                && !(fase == 2 && cor.contains("roxo"));

        if (certo) {

            inimigoVida -= 25;
            pontos += 10;

        } else {

            inimigoVida = Math.min(100, inimigoVida + 10);
            vida -= 20;
        }

        if (inimigoVida <= 0) {

            moedas += 20;
            fase++;

            if (fase >= 6) {
                ManuseioCenas.abrirBoss();

            } else {
                ManuseioCenas.abrirRecompensa();
            }

            return;
        }

        if (vida <= 0) {

            vida = 100;
            inimigoVida = 55;

            new Alert(
                    Alert.AlertType.INFORMATION,
                    "Moranguinho perdeu esta batalha. Tente novamente!"
            ).showAndWait();
        }

        status.setText(
                "Sua vida: " + vida
                + "     Vida da lagarta: " + inimigoVida
                + "     Moedas: " + moedas
        );
    }


    // TELA DE RECOMPENSA

    private void recompensa() {

        titulo("Área purificada!");

        imagem("fragmento.png", 170);

        area.getChildren().add(
                new Label("Você recebeu 20 Moedas Prismáticas e um Fragmento Prismático!")
        );

        area.getChildren().add(
                botao("Ir para a Loja", () -> ManuseioCenas.abrirLoja())
        );
    }


    // TELA DA LOJA

    private void loja() {

        titulo("Loja Prismática");

        imagem("loja.png", 650);

        area.getChildren().add(new Label("Moedas: " + moedas));

        ChoiceBox<String> escolhaItem = new ChoiceBox<>();

        escolhaItem.getItems().addAll(
                "Poção de vida - 20 moedas",
                "Poção de energia - 25 moedas",
                "Cristal protetor - 30 moedas"
        );

        area.getChildren().add(escolhaItem);

        area.getChildren().add(
                botao("Comprar", () -> {

                    if (escolhaItem.getValue() == null) {
                        alerta("Escolha um item.");
                        return;
                    }

                    int custo = escolhaItem.getValue().contains("vida")
                            ? 20
                            : escolhaItem.getValue().contains("energia")
                                    ? 25
                                    : 30;

                    if (moedas < custo) {
                        alerta("Moedas insuficientes.");
                        return;
                    }

                    moedas -= custo;

                    if (escolhaItem.getValue().contains("vida")) {
                        vida = Math.min(100, vida + 30);
                    }

                    alerta("Compra realizada!");

                    ManuseioCenas.abrirLoja();
                })
        );

        area.getChildren().add(
                botao("Continuar para upgrades", () -> ManuseioCenas.abrirUpgrades())
        );

        area.getChildren().add(
                botao("Inventário", () -> ManuseioCenas.abrirInventario())
        );
    }


    // TELA DE UPGRADES

    private void upgrades() {

        titulo("Upgrades");

        area.getChildren().add(
                new Label("Moedas: " + moedas + " | Vida: " + vida)
        );

        ChoiceBox<String> escolhaUpgrade = new ChoiceBox<>();

        escolhaUpgrade.getItems().addAll(
                "Mais vida - 20 moedas",
                "Mais dano - 30 moedas",
                "Mais velocidade - 25 moedas"
        );

        area.getChildren().add(escolhaUpgrade);

        area.getChildren().add(
                botao("Comprar upgrade", () -> {

                    if (escolhaUpgrade.getValue() == null) {
                        alerta("Escolha um upgrade.");
                        return;
                    }

                    int custo = escolhaUpgrade.getValue().contains("vida")
                            ? 20
                            : escolhaUpgrade.getValue().contains("dano")
                                    ? 30
                                    : 25;

                    if (moedas < custo) {
                        alerta("Moedas insuficientes.");
                        return;
                    }

                    moedas -= custo;

                    if (escolhaUpgrade.getValue().contains("vida")) {
                        vida += 20;
                    }

                    alerta("Upgrade adquirido!");

                    ManuseioCenas.abrirUpgrades();
                })
        );

        area.getChildren().add(
                botao("Próxima área", () -> ManuseioCenas.abrirGameplay())
        );
    }


    // TELA DE INVENTÁRIO

    private void inventario() {

        titulo("Inventário");

        imagem("inventario.png", 650);

        area.getChildren().add(
                new Label("Moedas: " + moedas + " | Vida: " + vida + " | Fragmentos: " + fase)
        );

        area.getChildren().add(
                new Label("Itens: Poções e cristais adquiridos durante a jornada.")
        );

        area.getChildren().add(
                botao("Voltar", () -> ManuseioCenas.abrirMapa())
        );
    }


    // TELA DO BOSS

    private void boss() {

        titulo("A batalha final");

        imagem("cafeteria.png", 850);

        imagem("lagarta_mutante.png", 180);

        area.getChildren().add(
                new Label("Use o poder dos cinco fragmentos para purificar a corrupção!")
        );

        area.getChildren().add(
                botao("Usar Spray Arco-Íris", () -> {

                    pontos += 100;
                    moedas += 50;

                    ManuseioCenas.abrirFinal();
                })
        );
    }


    // TELA DE FINALIZAÇÃO

    private void finalizacao(int n) {

        area.getChildren().clear();

        if (n >= 4) {

            area.getChildren().add(
                    botao("Voltar ao menu", () -> ManuseioCenas.abrirMenu())
            );

            return;
        }

        imagem(String.format("final%02d.png", n + 1), 850);

        Label lblTexto = new Label();

        lblTexto.setWrapText(true);
        lblTexto.setMaxWidth(820);
        lblTexto.setFont(Font.font(20));

        area.getChildren().add(lblTexto);

        textoDigitado(fim[n], lblTexto, () -> {});

        area.getChildren().add(
                botao("Continuar", () -> finalizacao(n + 1))
        );
    }


    // TELA DE RANKING

    private void ranking() {

        titulo("Ranking");

        area.getChildren().add(
                new Label("Pontuação desta jornada: " + pontos)
        );

        area.getChildren().add(
                botao("Voltar", () -> ManuseioCenas.abrirMenu())
        );
    }


    // TELA DE CRÉDITOS

    private void creditos() {

        titulo("Créditos");

        area.getChildren().add(
                new Label("Strawberry's Last Day")
        );

        area.getChildren().add(
                new Label("Desenvolvimento: Lívia de Almeida Cristaldo e Davi Nunes Firmino")
        );

        area.getChildren().add(
                botao("Voltar", () -> ManuseioCenas.abrirMenu())
        );
    }


    // MENSAGENS DE ALERTA

    private void alerta(String mensagem) {

        new Alert(
                Alert.AlertType.INFORMATION,
                mensagem
        ).showAndWait();
    }
}
