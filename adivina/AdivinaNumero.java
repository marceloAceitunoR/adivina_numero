//M4_AE3_ABP-Ejercicio individual | Marcelo Aceituno | JAVA0079
package adivina;

public class AdivinaNumero {

    public static String compararNumeros(int intento, int numeroSecreto) {
        if (intento == numeroSecreto) {
            return "¡Has conseguido adivinar el número!";
        } else if (intento < numeroSecreto) {
            return "Intenta con un número más grande.";
        } else {
            return "Intenta con un número más pequeño.";
        }
    }

}