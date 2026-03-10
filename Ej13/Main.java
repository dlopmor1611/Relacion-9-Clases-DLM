package Ej13;

public class Main {

    public static void main(String[] args) {

        Cubo c1 = new Cubo(10);
        Cubo c2 = new Cubo(5);

        c1.llenar();
        System.out.println(c1);
        System.out.println(c2);

        System.out.println();

        c1.pasarA(c2);
        System.out.println(c1);
        System.out.println(c2);

        System.out.println();
        
        c2.vaciar();
        System.out.println(c1);
        System.out.println(c2);

        System.out.println();
        
        c1.añadir(3);
        System.out.println(c1);

        System.out.println();
        
        c1.quitar(2);
        System.out.println(c1);
    }
}