import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        String op = "";
        while (!op.equalsIgnoreCase("n")) {
            System.out.println("Digite um número: ");

            int num = sc.nextInt();


            if (num == 0) {
                System.out.println("Este Número é ZERO");
            } else if (num % 2 == 0) {
                System.out.println("Número é par");
            } else {
                System.out.println("Este número é impar");
            }

            System.out.println("quer continuar ? (s/n)");
            op = sc.next();
        }
    }
}
