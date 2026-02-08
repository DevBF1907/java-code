import java.util.Scanner;

public class Ex1 {

public static void main(String[] args) {
    var scanner = new Scanner(System.in);

    System.out.println("Digite a seu nome : ");
    var nome = scanner.next();

    System.out.println("Digite a sua idade : ");
    var idade = scanner.nextInt();


    var condicao = (idade >= 18);

    var mensagem = condicao ?
            nome + " voce é de maior" :
            nome  + " voce é de menor";

/*    System.out.println(mensagem);*/

    System.out.println(condicao ?
            nome + " voce é de maior" :
            nome  + " voce é de menor");
/*
 if(idade >=18 ) {
        System.out.printf("%s é de maior", nome);
    }else{
        System.out.printf("%s é de menor", nome);
        }

*/


}






 }

