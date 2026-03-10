package Ej05;

public class Main {
        public static void main(String[] args) {

        MiBicicleta miBici = new MiBicicleta();

        System.out.println("Color: " + miBici.color);
        System.out.println("Velocidad: " + miBici.velocidad);
        System.out.println("Marcha: " + miBici.marcha);

        System.out.println();

        miBici.Avanzar();
        System.out.println("Velocidad después de avanzar: " + miBici.velocidad);

        miBici.cambiarMarcha(3);
        System.out.println("Marcha después de cambiar: " + miBici.marcha);

        miBici.Frenar();
        System.out.println("Velocidad después de frenar: " + miBici.velocidad);

    }
}