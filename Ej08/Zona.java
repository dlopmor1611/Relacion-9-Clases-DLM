package Ej08;

public class Zona {

    private int entradasPorVender;

    public Zona(int n) {
        this.entradasPorVender = n;
    }

    public int getEntradasPorVender() {
        return entradasPorVender;
    }

    public void vender(int n){
        if ( this.entradasPorVender == 0 ) {
            System.out.println("Lo sentimos las entradas para esa Zona están agotadas");
        } else if ( this.entradasPorVender < n ) {
            System.out.println("Solo me quedan " + this.entradasPorVender + " entradas para esa zona");
        }

        if ( this.entradasPorVender >= n ) {
            entradasPorVender -= n;
            System.out.println("Aqui tiene sus " + n + " entradas, gracias");
        }
    }
}