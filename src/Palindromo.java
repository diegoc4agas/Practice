import java.util.Scanner;

public class Palindromo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Olá Humano, digite uma palavra:");
        String palavra = sc.nextLine().toLowerCase();
        String invertida = new StringBuilder(palavra).reverse().toString();

        if (palavra.equals(invertida)){
            System.out.println("Isto é um palíndromo!");
        } else {
            System.out.println("Não é um palíndromo");

        }
        sc.close();
    }
}
