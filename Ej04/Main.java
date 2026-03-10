package Ej04;

public class Main {
    public static void main(String[] args) {

        Autobus miAutobus = new Autobus();

        miAutobus.matricula = "1234ABC";
        miAutobus.modelo = "Volvo 7700";
        miAutobus.potenciaCV = 250;
        miAutobus.setNumeroPlazas(50);

        System.out.println("Matrícula: " + miAutobus.getMatricula());
        System.out.println("Modelo: " + miAutobus.getModelo());
        System.out.println("Potencia: " + miAutobus.getPotenciaCV() + " CV");
        System.out.println("Número de plazas: " + miAutobus.getNumeroPlazas());
    }
}