// Aula16.java
package ifgoiano.aula16;

import java.util.ArrayDeque; // Implementação moderna de Deque
import java.util.Deque;      // Interface Deque
import java.util.Scanner;    // Para entrada do usuário

/**
 * @author Ananda
 * Aplicação Java para verificar se uma palavra é um palíndromo,
 * utilizando obrigatoriamente a estrutura de dados Deque.
 */
public class Aula16 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Verificador de Palíndromo (com DEQUE) ---");
        System.out.print("Digite uma palavra (sem espaços ou acentos): ");
        String palavra = scanner.nextLine();

        // Normalização: Converter para minúsculas para ignorar caixa (ex: "Ovo" == "ovo")
        String palavraNormalizada = palavra.toLowerCase();

        // Chama a função de verificação
        if (isPalindromo(palavraNormalizada)) {
            System.out.println("Resultado: A palavra '" + palavra + "' É UM PALÍNDROMO.");
        } else {
            System.out.println("Resultado: A palavra '" + palavra + "' NÃO é um palíndromo.");
        }

        scanner.close();
    }

    /**
     * Verifica se a string fornecida é um palíndromo usando a lógica de Deque.
     *
     * @param palavra String normalizada (preferencialmente minúscula).
     * @return true se for palíndromo, false caso contrário.
     */
    public static boolean isPalindromo(String palavra) {
        // Se a palavra for nula ou vazia, consideramos palíndromo
        if (palavra == null || palavra.isEmpty()) {
            return true;
        }

        // 1. Inicializa o Deque
        Deque<Character> deque = new ArrayDeque<>();

        // 2. Adiciona todos os caracteres da palavra no Deque
        for (char c : palavra.toCharArray()) {
            deque.addLast(c);
        }

        // 3. Processo de verificação
        // Enquanto o Deque tiver mais de 1 elemento, comparamos as pontas
        while (deque.size() > 1) {
            // removeFirst() remove o primeiro elemento (início)
            char inicio = deque.removeFirst();
            // removeLast() remove o último elemento (fim)
            char fim = deque.removeLast();

            // Se os caracteres das pontas forem diferentes, não é palíndromo
            if (inicio != fim) {
                return false;
            }
        }

        // Se o loop terminar (deque ficou com 0 ou 1 elemento), é palíndromo.
        return true;
    }
}