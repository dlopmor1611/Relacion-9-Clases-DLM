package Ej07;

public class Pizza {

    String tipo;
    String tamaño;

    private String estado = "pedida";

    static int totalPedidas = 0;
    static int totalServidas = 0;

    public Pizza(String tipo, String tamaño) {
        this.tipo = tipo;
        this.tamaño = tamaño;
        
        totalPedidas++;
    }

    void sirve() {

        if ( estado.equals("pedida") ) {
            estado = "servida";

            totalPedidas--;
            totalServidas++;

        } else {
            
            System.out.println("Esta pizza ya se sirvió");

        }
    }

    public static int getTotalPedidas() {
        return totalPedidas;
    }

    public static int getTotalServidas() {
        return totalServidas;
    }

    @Override
    public String toString() {
        return "Pizza " + tipo + " " + tamaño + ", " + estado;
    }

}