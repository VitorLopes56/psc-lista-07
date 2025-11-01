import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> notas = new ArrayList<>();
        double soma = 0;

        while (true) {
            System.out.print("Digite uma nota (-1 para encerrar): ");
            double nota = sc.nextDouble();
            if (nota == -1) break;
            notas.add(nota);
            soma += nota;
        }

        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota foi informada.");
            sc.close();
            return;
        }

        System.out.println("\nQuantidade de notas lidas: " + notas.size());

        System.out.println("Notas na ordem informada:");
        for (double n : notas) {
            System.out.print(n + " ");
        }

        System.out.println("\n\nNotas na ordem inversa:");
        List<Double> inversa = new ArrayList<>(notas);
        Collections.reverse(inversa);
        for (double n : inversa) {
            System.out.println(n);
        }

        double media = soma / notas.size();
        System.out.printf("\nSoma das notas: %.2f\n", soma);
        System.out.printf("Média das notas: %.2f\n", media);

        long acimaMedia = notas.stream().filter(n -> n > media).count();
        long abaixoDeSete = notas.stream().filter(n -> n < 7).count();

        System.out.println("Notas acima da média: " + acimaMedia);
        System.out.println("Notas abaixo de 7: " + abaixoDeSete);

        System.out.println("\nPrograma encerrado. Obrigado!");
        sc.close();
    }
}