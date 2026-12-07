
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.strawberryslastdaygame;

/**
 *
 * @author livia_y8wdy01
 */
public class Jogador {

    private int energia;
    private int moedasPrismaticas;
    private int fragmentosPrismaticos;
    private int id;

    private boolean fragmentoAzul;
    private boolean fragmentoAmarelo;
    private boolean fragmentoVerde;
    private boolean fragmentoRosa;
    private boolean fragmentoRoxo;

    public Jogador() {
        energia = 100;
        moedasPrismaticas = 0;
        fragmentosPrismaticos = 0;

        fragmentoAzul = false;
        fragmentoAmarelo = false;
        fragmentoVerde = false;
        fragmentoRosa = false;
        fragmentoRoxo = false;
    }
    
    public int getId() {
    return id;
    }

    public void setId(int id) {
    this.id = id;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getMoedasPrismaticas() {
        return moedasPrismaticas;
    }

    public void setMoedasPrismaticas(int moedasPrismaticas) {
        this.moedasPrismaticas = moedasPrismaticas;
    }

    public int getFragmentosPrismaticos() {
        return fragmentosPrismaticos;
    }

    public void setFragmentosPrismaticos(int fragmentosPrismaticos) {
        this.fragmentosPrismaticos = fragmentosPrismaticos;
    }

    public boolean getFragmentoAzul() {
        return fragmentoAzul;
    }

    public void setFragmentoAzul(boolean fragmentoAzul) {
        this.fragmentoAzul = fragmentoAzul;
    }

    public boolean getFragmentoAmarelo() {
        return fragmentoAmarelo;
    }

    public void setFragmentoAmarelo(boolean fragmentoAmarelo) {
        this.fragmentoAmarelo = fragmentoAmarelo;
    }

    public boolean getFragmentoVerde() {
        return fragmentoVerde;
    }

    public void setFragmentoVerde(boolean fragmentoVerde) {
        this.fragmentoVerde = fragmentoVerde;
    }

    public boolean getFragmentoRosa() {
        return fragmentoRosa;
    }

    public void setFragmentoRosa(boolean fragmentoRosa) {
        this.fragmentoRosa = fragmentoRosa;
    }

    public boolean getFragmentoRoxo() {
        return fragmentoRoxo;
    }

    public void setFragmentoRoxo(boolean fragmentoRoxo) {
        this.fragmentoRoxo = fragmentoRoxo;
    }

    //FAZER CALCULO TOTAL DOS FRAGMENTOS
    String calcularTotal() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}