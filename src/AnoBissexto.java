import java.util.Scanner;

public class AnoBissexto {
    public static void main(String[] args) {
        int n1;
        Scanner scanf = new Scanner(System.in);
        System.out.println("Informe um ano: ");
        n1 = scanf.nextInt();

        if((n1 % 4 == 0 && n1 % 100 != 0) || (n1 % 400 == 0)) {
            System.out.println("Seu ano é bissexto!");
        }
        else{
            System.out.println("Seu ano nao é bissexto!");
        }
    }
}
