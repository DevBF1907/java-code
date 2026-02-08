package classes;

public record Pessoa(String nome) {


    public String getInfo(){
        return "nome: " + nome;
    }
}
