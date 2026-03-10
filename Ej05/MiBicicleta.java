package Ej05;

public class MiBicicleta {
    String color = "negro";
    int velocidad = 0;
    int marcha = 2;

    public void cambiarMarcha(int nuevaMarcha) {
        this.marcha = nuevaMarcha;
    }

    
    public void Avanzar() {
        velocidad = velocidad + 1;
    }

    public void Frenar() {
        if (velocidad > 0) {
            velocidad = velocidad - 1;
        }
    }
}