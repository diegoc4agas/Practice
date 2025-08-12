import java.util.Scanner;

public class Adivinha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int segredo = (int)(Math.random() * 10) + 1;
        int tentativas = 3;

        while (tentativas > 0){
            System.out.print("Adivinhe um número entre 1 a 10: ");
            int num = sc.nextInt();
            if (num == segredo){
                System.out.println("Acertou, meus parabéns!");
                break;
            }
            else {
                tentativas--;
                System.out.println("Errou, tentativas restantes: " + tentativas);
            }
            if (tentativas == 0){
                System.out.println("Fim de jogo, o número era: " + segredo);
            }
        }
        sc.close();
    }
}
