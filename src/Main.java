import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite um número positivo: ");
        int n = scanner.nextInt();

        System.out.println("Crescente:");
        for (int i = 0; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("Decrescente:");
        for (int i = n; i >= 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        if (nome.length() > 6) {
            System.out.println("Nome repetido " + n + " vezes:");
            for (int i = 0; i < n; i++) {
                System.out.println(nome);
            }
        } else {
            System.out.println("Nome (1 vez):");
            System.out.println(nome);
        }

        scanner.close();
    }
}