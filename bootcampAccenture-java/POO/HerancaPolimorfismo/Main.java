package HerancaPolimorfismo;

import classes.Pessoa;
import classes.main;

public class Main {
    public static void main(String[] args) {

       /* ClassPessoa p1 = new ClassPessoa();
        Aluno al1 = new Aluno();

        p1.nome= "cleyton";
        System.out.println(p1.apresentar());

        al1.nome = "Raimundo";
        al1.idade = 24;
        al1.matricula = "01716900";

        al1.estudando();
        System.out.println(al1.apresentar());*/

        Funcionario f1 = new Desenvolvedor();
        Funcionario f2 = new DataAnalyst();

        System.out.println(f1.calcularSalario());

    }
}
