import java.util.Scanner;

public class exSwitchCase {

 public static void main(String[] args) {
     var scanner = new Scanner(System.in);

     System.out.println("informe um número de 1 até 4 ");
     var op = scanner.nextInt();

     switch (op){
     /*    case 1:
             System.out.println("casa");
             break;
         case 2:
             System.out.println("predio");
             break;
         case 3:
            case 4:
                System.out.println("moradia");
                break;
         default:
             System.out.println("error");*/
         case 1, 4 -> {
             var day = op == 1 ? "cabeça" : "pé";
             System.out.println(day);
         }
         case 2 -> System.out.println("ombro");
         case 3 -> System.out.println("joelho");
         default -> System.out.println("error");

     }
    }
}
