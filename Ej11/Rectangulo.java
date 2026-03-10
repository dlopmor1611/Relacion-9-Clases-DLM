package Ej11;

public class Rectangulo {

    int base;
    int altura;

    private static int numRectangulos = 0;

    public Rectangulo(int base, int altura) {
        this.base = base;
        this.altura = altura;

        numRectangulos++;
    }

    static int getRectangulosCreados() {
        return numRectangulos;
    }

    @Override
    public String toString() {

        String resultado = "";

        for (int i = 0; i < altura; i++) {
            for (int j = 0; j < base; j++) {
                resultado+="*";
            }

            resultado += "\n";
        }

        return resultado;
    }   
}