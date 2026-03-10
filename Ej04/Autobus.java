package Ej04;

public class Autobus {
    String matricula;
    String modelo;
    int potenciaCV;
    private int numeroPlazas;

    public void setNumeroPlazas(int numPlazas) {
        numeroPlazas = numPlazas;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getModelo() {
        return modelo;
    }

    public int getPotenciaCV() {
        return potenciaCV;
    }

    public int getNumeroPlazas() {
        return numeroPlazas;
    }
}