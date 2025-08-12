import java.util.Scanner;

public class AnoBissexto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Informe um ano aleatório: ");
        int ano = sc.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0){
            System.out.println("Ano Bissexto"); //Ano com 366 dias
        }
        else{
            System.out.println("Ano não Bissexto"); //Ano com 365 dias
        }
        sc.close();
    }
}
