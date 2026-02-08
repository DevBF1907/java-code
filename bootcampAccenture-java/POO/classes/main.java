package classes;

public class main {
    public static void main(String[] args) {
        Personagem cleyton = new Personagem();

        cleyton.setNome("Alberto");
        cleyton.setIdade(12);
        cleyton.setClasse("Raparigueiro");

        System.out.printf(
                "NOME: %s | IDADE: %d | CLASSE: %s%n",
                cleyton.getNome(),
                cleyton.getIdade(),
                  cleyton.getClasse()
        );


        //trabalhando com record - > objetos imutaveis

        Pessoa p1 = new Pessoa("Brenno");

        System.out.println(p1);
        System.out.println(p1.nome());

        System.out.println(p1.getInfo());
    }


}
