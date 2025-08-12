import java.time.LocalDateTime;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print(">>>>MENU<<<<\n 1 - Saudação\n 2 - Data e Hora\n 3 - Sair\n Escolha: ");
            int menu = sc.nextInt();
            switch (menu) {
                case 1:
                    System.out.println("Bom dia, humano :)");
                    break;
                case 2:
                    System.out.println(LocalDateTime.now());
                    break;
                case 3:
                    System.out.println("O programa será encerrado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            if (menu == 3) break;
        }
        sc.close();
    }
}
