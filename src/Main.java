import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o numero: ");
        int numero = sc.nextInt();
        System.out.print("Multiplicar até quanto: ");
        int tabuada = sc.nextInt();

        int i = 1;

        while(i <= tabuada) {
            System.out.println(numero * i);
            i++;
        }

        System.out.println("Tabuada Finalizada!");




        //PRÓXIMO PROGRAMA *****

        boolean verificacao = true;

        do{
            System.out.println("Voce quer continuar? [S/n] : ");
            String resposta = sc.next();

            if (resposta.equals("S") || resposta.equals("s")) {
                System.out.println("Digite uma frase: ");
                sc.nextLine();
                String frase = sc.nextLine();
                System.out.println("Sua frase é : " + frase);
                resposta = "";
            } else {
                System.out.println("Muito obrigado por utilizar o nosso programa, espero que tenha gostado");
                verificacao = false;
            }

        }while (verificacao);

    }
}