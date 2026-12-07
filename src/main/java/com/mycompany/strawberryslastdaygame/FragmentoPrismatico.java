
package com.mycompany.strawberryslastdaygame;

public class FragmentoPrismatico {

    private int fragmentoAzul;
    private int fragmentoAmarelo;
    private int fragmentoVerde;
    private int fragmentoRosa;
    private int fragmentoRoxo;

    public FragmentoPrismatico() {

        fragmentoAzul = 0;
        fragmentoAmarelo = 0;
        fragmentoVerde = 0;
        fragmentoRosa = 0;
        fragmentoRoxo = 0;
    }

    public int getFragmentoAzul() {
        return fragmentoAzul;
    }

    public void setFragmentoAzul(int fragmentoAzul) {
        this.fragmentoAzul = fragmentoAzul;
    }

    public int getFragmentoAmarelo() {
        return fragmentoAmarelo;
    }

    public void setFragmentoAmarelo(int fragmentoAmarelo) {
        this.fragmentoAmarelo = fragmentoAmarelo;
    }

    public int getFragmentoVerde() {
        return fragmentoVerde;
    }

    public void setFragmentoVerde(int fragmentoVerde) {
        this.fragmentoVerde = fragmentoVerde;
    }

    public int getFragmentoRosa() {
        return fragmentoRosa;
    }

    public void setFragmentoRosa(int fragmentoRosa) {
        this.fragmentoRosa = fragmentoRosa;
    }

    public int getFragmentoRoxo() {
        return fragmentoRoxo;
    }

    public void setFragmentoRoxo(int fragmentoRoxo) {
        this.fragmentoRoxo = fragmentoRoxo;
    }

    public int calcularTotal() {

        return fragmentoAzul
                + fragmentoAmarelo
                + fragmentoVerde
                + fragmentoRosa
                + fragmentoRoxo;
    }
}
