package Ej08;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        Zona z1 = new Zona(1000);
        Zona z2 = new Zona(200);
        Zona z3 = new Zona(25);

        Scanner teclado = new Scanner(System.in);

        int opc = 0, opcZonas = 0;
        int numEntradas = 0;

        do {
            
            MenuOpciones();
            opc = teclado.nextInt();

            System.out.println();

            switch ( opc ) {
                case 1:
                    System.out.println("Entradas Libres en:");
                    System.out.println("Zona 1: " + z1.getEntradasPorVender());
                    System.out.println("Zona 2: " + z2.getEntradasPorVender());
                    System.out.println("Zona 3: " + z3.getEntradasPorVender());
                break;

                case 2:
                    MenuZonas(z1, z2, z3);

                    do {
                        opcZonas = teclado.nextInt();

                        switch ( opcZonas ) {
                            case 1:
                                System.out.print("Cuantas entradas quieres: ");

                                numEntradas = teclado.nextInt();
                                z1.vender(numEntradas);
                            
                            break;

                            case 2:
                                System.out.print("Cuantas entradas quieres: ");

                                numEntradas = teclado.nextInt();
                                z2.vender(numEntradas);

                            break;

                            case 3:
                                System.out.print("Cuantas entradas quieres: ");

                                numEntradas = teclado.nextInt();
                                z3.vender(numEntradas);
                                
                            break;
                        
                            default:
                                System.out.println("Esta no es una de las zonas que tenemos");
                            break;
                        }

                    } while ( !(opcZonas >= 1 && opcZonas <= 3) );
                    
                break;      
                            
                case 3:
                    System.out.println("Saliendo del Programa...");
                break;
            
                default:

                break;
            }

            System.out.println();

        } while ( opc != 3 );

        teclado.close();
    }

    public static void MenuOpciones() {
        System.out.print("1. Mostrar número de entradas libres \n2. Vender Entradas \n3. Salir \nElija una opción: ");
    }

    public static void MenuZonas(Zona z1, Zona z2, Zona z3) {
        System.out.print(
            "1. Sala Principal (" + z1.getEntradasPorVender() + " Entradas por vender)\n" + 
            "2. Zona Compra-Venta (" + z2.getEntradasPorVender() + " Entradas por vender)\n" +
            "3. Zona VIP (" + z3.getEntradasPorVender() + " Entradas por vender)\n" +
            "De que Zona quiere comprar entradas: "
        );
    }
}