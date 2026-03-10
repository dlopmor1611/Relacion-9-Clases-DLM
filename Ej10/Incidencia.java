package Ej10;

public class Incidencia {

    int puesto;
    String problema;

    private int codigo; 
    private static int contador = 1; 

    private static int numPendientes = 0;

    private String estado = "Pendiente";

    public Incidencia(int puesto, String problema) {
        this.puesto = puesto;
        this.problema = problema;

        this.codigo = contador++;

        numPendientes++;
    }

    void resuelve(String s) {

        if ( estado.equals("Pendiente") ) {
            estado = "Resuelta - " + s;
            numPendientes--;
        } else {

            System.out.println("No se puede resolver una Incidencia que está ya resuelta");
        }

    }

    static int getPendientes() {
        return numPendientes;
    }

    @Override
    public String toString() {
        return "Incidencia " + codigo + " - Puesto: " + puesto + " - " + problema + " - " + estado;
    }

}   