
import java.util.Scanner;

public class SimularLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String login = "";
        String senha = "";
        int op = 0;


        while(!(op == 4) ) {

            System.out.println("\n1 - CADASTRO");
            System.out.println("2 - LOGIN");
            System.out.println("3 - LISTAR DADOS");
            System.out.println("4 - SAIR");

            op = sc.nextInt();



            switch (op) {
                case 1:
                    System.out.println("Digite o Login: ");
                    login = sc.next();
                    System.out.println("Difite sua Senha: ");
                    senha = sc.next();

                    System.out.println("Cadastrado com sucesso!!");
                    break;

                case 2:
                    if(login.isEmpty() || senha.isEmpty()){
                        System.out.println("Você precisa se cadastrar antes de fazer o login!!\n");
                        break;
                    }else{
                        System.out.println("Login: ");
                        String veriLogin = sc.next();

                        System.out.println("Senha: ");
                        String veriSenha = sc.next();


                        if(login.equals(veriLogin) && senha.equals(veriSenha)){
                            System.out.println("Login realizado com sucesso !!\n");
                        }else{
                            System.out.println("Login ou senha invalidos !!\n");
                        }
                    }
                    break;

                case 3:
                    if(login.isEmpty() || senha.isEmpty()){
                        System.out.println("\nVocê precisa se cadastrar antes de pedir seus dados !!\n");
                        break;
                    }else {
                        System.out.printf("seu login é este %s", login);

                        System.out.printf("sua senha é esta %s", senha);
                        break;
                    }
                case 4:
                    System.out.println("\nSaindo....");
                    break;
                default:
                    System.out.println("Error");

            }
        }
    }
}