package Ej12;

public class Linea {

    Punto p1;
    Punto p2;

    public Linea(Punto p1, Punto p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    @Override
    public String toString() {
        return "Línea formada por los puntos (" + p1.x + ", " + p1.y + ") y (" + p2.x + ", " + p2.y + ")";
    }
}