package Ej11;

public class Piramide {

    int altura;

    private static int numPiramides = 0;

    public Piramide(int altura) {
        this.altura = altura;

        numPiramides++;
    }

    static int getPiramidesCreadas() {
        return numPiramides;
    }
    
    @Override
    public String toString() {

        String resultado = "";

        for (int fila = 0; fila < altura; fila++) {

            for (int i = 0; i < altura - fila - 1; i++) {
                resultado += " ";
            }

            for (int i = 0; i < 2 * fila + 1; i++) {
                resultado += "*";
            }

            resultado += "\n";
        }

        return resultado;
    }
}