package HerancaPolimorfismo.desafio;

public class Veiculo {

    private  String marca;
    Boolean ligado = false;

    public Veiculo(String marca){
        this.marca = marca;
    }
    public void ligar(){
        ligado = true;
        System.out.println("Ligando o Carro...");
    }

    public void desligar(){
        ligado = false;
        System.out.println("Desligando o Carro...");
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
}
