import java.util.Scanner;

public class exWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

/*        String nome = "sair";*/
        String nome = "";

        while (/*!nome.equalsIgnoreCase("sair") */true) {
            System.out.println("Digite um nome ");
            nome = sc.next();

            if (nome.equalsIgnoreCase("sair")) {
                break;
            }

            // primeiro ele roda a condição e depois verifica
            do {
                System.out.println("Digite um nome ");
                nome = sc.next();

            } while (!nome.equalsIgnoreCase("sair")) ;
            }
        }

    }