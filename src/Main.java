import java.util.Scanner;

public class Main {

    // Função recursiva para inverter uma string
    public static String inverter(String s) {
        /*
         * Condição de parada:
         * Quando o tamanho da string for 0 ou 1, ela já está "invertida".
         */
        if (s.length() <= 1) {
            return s;
        }

        /*
         * Passo recursivo:
         * O último caractere da string (s.substring(s.length()-1))
         * + inversão do restante da string (s.substring(0, s.length()-1)).
         * Assim, escrevemos o termo n em função do termo anterior.
         */
        return s.substring(s.length() - 1) + inverter(s.substring(0, s.length() - 1));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada da string
        System.out.print("Digite uma palavra: ");
        String entrada = scanner.nextLine();

        // Chamada da função recursiva
        String invertida = inverter(entrada);

        // Saída
        System.out.println("String invertida: " + invertida);

        scanner.close();
    }
}
