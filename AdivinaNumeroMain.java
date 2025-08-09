//M4_AE3_ABP-Ejercicio individual | Marcelo Aceituno | JAVA0079
import java.util.ArrayList;

import adivina.AdivinaNumero;

public class AdivinaNumeroMain {
    public static void main(String[] args) {
        int numeroSecreto = (int) (Math.random() * 100) + 1; // Genera número entre 1-100
        ArrayList<Integer> intentos = new ArrayList<>();
        String mensaje = "";

        while (true) {
            System.out.print("Por favor ingresa un número entre 1 - 100: ");
            String linea = System.console().readLine();

            int intento;
            try {
                intento = Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Por favor ingresa un número entero.");
                continue;
            }

            intentos.add(intento);
            mensaje = AdivinaNumero.compararNumeros(intento, numeroSecreto);
            System.out.println(mensaje);

            if (intento == numeroSecreto) {
                break;
            }
        }

        System.out.println("*** Numero secreto es= "+numeroSecreto);

        System.out.println("Te tomó " + intentos.size() + " intentos adivinar el número.");
        for (int i : intentos) {
            System.out.print(i + " ");
        }
        System.out.println(); 
    }  

}