package Ej09;

public class Tiempo {

    private int horas;
    private int minutos;
    private int segundos;


    public Tiempo(int horas, int minutos, int segundos) {
        this.horas = horas;
        this.minutos = minutos;
        this.segundos = segundos;
    }

    public Tiempo suma(Tiempo otra) {
        return new Tiempo(
            this.horas + otra.horas,
            this.minutos + otra.minutos,
            this.segundos + otra.segundos
        ).factoriza(); 
    }

    public Tiempo resta(Tiempo otra) {
        return new Tiempo(
            this.horas - otra.horas,
            this.minutos - otra.minutos,
            this.segundos - otra.segundos
        ).factoriza();
    }

    public Tiempo factoriza() {

        int totalSegundos = horas * 3600 + minutos * 60 + segundos;

        int h = totalSegundos / 3600;
        int m = (totalSegundos % 3600) / 60;
        int s = totalSegundos % 60;

        if (s < 0) {
            s += 60;
            m--;
        }
        if (m < 0) {
            m += 60;
            h--;
        }

        return new Tiempo(h, m, s);
    }

    @Override
    public String toString() {
        return horas + " h " + minutos + " min " + segundos + " s";
    }

}