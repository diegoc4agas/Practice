import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Olá humano, informe um número de 1 a 10?");
        int tabuada = sc.nextInt();

        for (int i = 1; i <= 10; i++){
            System.out.println(tabuada + " x " + i + " = " +(tabuada * i));
        }
        sc.close();
    }
}
