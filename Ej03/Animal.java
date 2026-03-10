package Ej03;

class Animal {
    String nombre;
    boolean tienePico;
    boolean estaDormido;

    void comer() {
        System.out.println(nombre + " está comiendo.");
    }

    void dormir() {
        System.out.println(nombre + " está durmiendo.");
    }

    void hacerSonido() {
        System.out.println(nombre + " hace un sonido.");
    }

}

class Mamifero {
    String nombre;

    void caminar() {
        System.out.println(nombre + " está caminando.");
    }

    void correr() {
        System.out.println(nombre + " está corriendo.");
    }

    void amamantar() {
        System.out.println(nombre + " está amamantando a sus crías.");
    }
}

class Ave {
    String nombre;

    void volar() {
        System.out.println(nombre + " está volando.");
    }

    void cantar() {
        System.out.println(nombre + " está cantando.");
    }

    void ponerHuevos() {
        System.out.println(nombre + " ha puesto huevos.");
    }
}

class Gato {
    String nombre;

    void maullar() {
        System.out.println(nombre + " dice: Miau!");
    }

    void arañar() {
        System.out.println(nombre + " está arañando.");
    }

    void jugar() {
        System.out.println(nombre + " está jugando con una pelota.");
    }
}

class Perro {
    String nombre;

    void ladrar() {
        System.out.println(nombre + " dice: Guau!");
    }

    void correrTrasPelota() {
        System.out.println(nombre + " está corriendo tras la pelota.");
    }

    void pasear() {
        System.out.println(nombre + " está siendo paseado.");
    }
}
