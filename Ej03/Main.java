package Ej03;

public class Main {
    public static void main(String[] args) {
        // Animal
        Animal animal = new Animal();
        animal.nombre = "Animal genérico";
        animal.estaDormido = false;
        animal.comer();
        animal.dormir();
        animal.hacerSonido();

        System.out.println();

        // Mamifero
        Mamifero mamifero = new Mamifero();
        mamifero.nombre = "Mamífero genérico";
        mamifero.caminar();
        mamifero.correr();
        mamifero.amamantar();

        System.out.println();

        // Ave
        Ave ave = new Ave();
        ave.nombre = "Loro";
        ave.volar();
        ave.cantar();
        ave.ponerHuevos();

        System.out.println();

        // Gato
        Gato gato = new Gato();
        gato.nombre = "Pelusa";
        gato.maullar();
        gato.arañar();
        gato.jugar();

        System.out.println();

        // Perro
        Perro perro = new Perro();
        perro.nombre = "Firulais";
        perro.ladrar();
        perro.correrTrasPelota();
        perro.pasear();
    }
}