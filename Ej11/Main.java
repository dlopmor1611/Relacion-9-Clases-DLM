package Ej11;

public class Main {

    public static void main(String[] args) {
        
        Piramide p1 = new Piramide(4);
        Piramide p2 = new Piramide(7);
        Rectangulo r1 = new Rectangulo(3, 4);
        Rectangulo r2 = new Rectangulo(1, 1);
        Rectangulo r3 = new Rectangulo(8, 6);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        System.out.println("Piramides creadas: " + Piramide.getPiramidesCreadas());
        System.out.println("Rectangulos creados: " + Rectangulo.getRectangulosCreados());
    }
}