package Ej06;

public class Main {
    public static void main(String[] args) {

        Fraccion f1 = new Fraccion(8, 12);
        Fraccion f2 = new Fraccion(3, 4);

        System.out.println("f1: " + f1); 
        System.out.println("f2: " + f2); 

        System.out.println("f1 invertida: " + f1.invierte());
        System.out.println(f1.simplifica());
        
        System.out.println("f1 x f2: " + f1.multiplica(f2).simplifica());
        System.out.println("f1 ÷ f2: " + f1.divide(f2).simplifica());
    }
}