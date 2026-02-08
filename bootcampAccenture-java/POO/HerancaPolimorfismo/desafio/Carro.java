package HerancaPolimorfismo.desafio;

public class Carro extends Veiculo{

    public Carro(String marca) {
        super(marca);
    }

    public void acelerar(){
        if(ligado) {
            System.out.println("Acelerando...");
        }else{
            System.out.println("Você precisa ligar o carro primeiro para poder acelerar o carro");
        }
    }
}
