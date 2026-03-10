package Ej09;

public class Main {

    public static void main(String[] args) {
        
        Tiempo t1 = new Tiempo(1, 20, 30);
        Tiempo t2 = new Tiempo(0, 54, 44);

        System.out.println(t1.suma(t2));

        System.out.println(t1.resta(t2));
    }
}