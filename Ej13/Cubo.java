package Ej13;

public class Cubo {

    private int capacidad;
    private int litros;

    public Cubo(int capacidad) {
        this.capacidad = capacidad;
        this.litros = 0;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getLitros() {
        return litros;
    }

    public void llenar() {
        litros = capacidad;
    }

    public void vaciar() {
        litros = 0;
    }

    public void añadir(int cantidad) {
        if (litros + cantidad <= capacidad) {
            litros += cantidad;
        } else {
            litros = capacidad;
        }
    }

    public void quitar(int cantidad) {
        if (litros - cantidad >= 0) {
            litros -= cantidad;
        } else {
            litros = 0;
        }
    }

    public void pasarA(Cubo destino) {

        int espacioLibre = destino.capacidad - destino.litros;

        if (this.litros <= espacioLibre) {
            destino.litros += this.litros;
            this.litros = 0;
        } else {
            destino.litros = destino.capacidad;
            this.litros -= espacioLibre;
        }
    }

    @Override
    public String toString() {
        return "Cubo (" + litros + "/" + capacidad + " litros)";
    }
}