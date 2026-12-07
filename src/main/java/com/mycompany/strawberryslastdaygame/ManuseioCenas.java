
package com.mycompany.strawberryslastdaygame;

public class ManuseioCenas {

    public static void trocarCena(String nome) {
        App.mudarTela(nome);
    }

    public static void abrirMenu() {
        trocarCena("menu");
    }

    public static void abrirIntroducao() {
        trocarCena("introducao");
    }

    public static void abrirMapa() {
        trocarCena("mapa");
    }

    public static void abrirGameplay() {
        trocarCena("gameplay");
    }

    public static void abrirRecompensa() {
        trocarCena("recompensa");
    }

    public static void abrirLoja() {
        trocarCena("loja");
    }

    public static void abrirUpgrades() {
        trocarCena("upgrades");
    }

    public static void abrirInventario() {
        trocarCena("inventario");
    }

    public static void abrirBoss() {
        trocarCena("boss");
    }

    public static void abrirFinal() {
        trocarCena("final");
    }

    public static void abrirRanking() {
        trocarCena("ranking");
    }

    public static void abrirCreditos() {
        trocarCena("creditos");
    }
}
