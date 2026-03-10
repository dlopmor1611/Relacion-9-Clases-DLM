package Ej06;

public class Fraccion {

    int numerador;
    int denominador;

    public Fraccion(int n, int d) {

        if (d == 0) {
            System.out.println("Denominador 0 no permitido. Se pone 1 por defecto.");
            d = 1;
        }
        this.numerador = n;
        this.denominador = d;

        if (denominador < 0) {
            numerador = -numerador;
            denominador = -denominador;
        }
    }

    Fraccion invierte() {
    return new Fraccion(denominador, numerador);

    }

    Fraccion simplifica() {
        int divisor = mcd(Math.abs(numerador), Math.abs(denominador));
        return new Fraccion(numerador / divisor, denominador / divisor);
    }

    Fraccion multiplica(Fraccion otra) {
        return new Fraccion(numerador * otra.numerador, denominador * otra.denominador);
    }

    Fraccion divide(Fraccion otra) {
        return new Fraccion(numerador * otra.denominador, denominador * otra.numerador);
    }
    
    static int mcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    @Override
    public String toString() {
        return numerador + "/" + denominador;
    }
}